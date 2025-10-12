package com.yash.pcms.service.impl;

import java.math.BigDecimal;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.transaction.annotation.Transactional;

import com.yash.pcms.dao.CartDao;
import com.yash.pcms.dao.ProductDao;
import com.yash.pcms.dao.UserDao;
import com.yash.pcms.model.Cart;
import com.yash.pcms.model.CartItem;
import com.yash.pcms.model.Product;
import com.yash.pcms.model.User;
import com.yash.pcms.service.CartService;

/**
 * Implementation of {@link CartService} that handles cart operations such as
 * adding items, updating quantities, removing items, clearing the cart, and calculating totals.
 * 
 * @author Ishwar G
 */
@Transactional
public class CartServiceImpl implements CartService {

    private static final Logger logger = LoggerFactory.getLogger(CartServiceImpl.class);

    private final CartDao cartDao;
    private final ProductDao productDao;
    private final UserDao userDao;

    /**
     * Constructs a CartServiceImpl with required DAOs.
     * 
     * @param cartDao the DAO for cart persistence
     * @param productDao the DAO for product lookup
     * @param userDao the DAO for user lookup
     */
    public CartServiceImpl(CartDao cartDao, ProductDao productDao, UserDao userDao) {
        this.cartDao = cartDao;
        this.productDao = productDao;
        this.userDao = userDao;
    }

    /**
     * Retrieves the cart for the user or creates a new one if none exists.
     * 
     * @param user the user whose cart is being retrieved or created
     * @return the user's cart
     */
    @Override
    public Cart getOrCreateCart(User user) {
        logger.debug("Fetching or creating cart for user ID: {}", user.getId());
        Optional<Cart> opt = cartDao.findByUser(user);
        if (opt.isPresent()) return opt.get();
        Cart cart = new Cart();
        cart.setUser(user);
        cart.setTotalAmount(BigDecimal.ZERO);
        logger.info("Creating new cart for user ID: {}", user.getId());
        return cartDao.save(cart);
    }

    /**
     * Adds a product to the user's cart or updates quantity if already present.
     * 
     * @param user the user performing the action
     * @param productId the ID of the product to add
     * @param qty the quantity to add
     * @return the updated cart
     */
    @Override
    public Cart addToCart(User user, Long productId, int qty) {
        logger.info("Adding product ID: {} with quantity: {} to cart for user ID: {}", productId, qty, user.getId());
        Cart cart = getOrCreateCart(user);
        Optional<Product> pOpt = productDao.findById(productId);
        if (!pOpt.isPresent()) {
            logger.warn("Product ID: {} not found", productId);
            throw new RuntimeException("Product not found");
        }
        Product product = pOpt.get();
        boolean found = false;
        for (CartItem ci : cart.getCartItems()) {
            if (ci.getProduct().getId().equals(productId)) {
                ci.setQuantity(ci.getQuantity() + qty);
                found = true;
                logger.debug("Updated quantity for existing cart item ID: {}", ci.getId());
                break;
            }
        }
        if (!found) {
            CartItem ci = new CartItem();
            ci.setProduct(product);
            ci.setQuantity(qty);
            ci.setCart(cart);
            cart.getCartItems().add(ci);
            logger.debug("Added new cart item for product ID: {}", productId);
        }
        recalc(cart);
        return cartDao.update(cart);
    }

    /**
     * Updates the quantity of a specific cart item. Removes the item if quantity is zero or less.
     * 
     * @param user the user performing the update
     * @param cartItemId the ID of the cart item
     * @param qty the new quantity
     * @return the updated cart
     */
    @Override
    public Cart updateItemQuantity(User user, Long cartItemId, int qty) {
        logger.info("Updating quantity for cart item ID: {} to {} for user ID: {}", cartItemId, qty, user.getId());
        Cart cart = getOrCreateCart(user);
        cart.getCartItems().removeIf(item -> item.getId() != null && item.getId().equals(cartItemId) && qty <= 0);
        cart.getCartItems().forEach(item -> {
            if (item.getId() != null && item.getId().equals(cartItemId)) {
                item.setQuantity(qty);
            }
        });
        recalc(cart);
        return cartDao.update(cart);
    }

    /**
     * Removes a specific item from the user's cart.
     * 
     * @param user the user performing the removal
     * @param cartItemId the ID of the cart item to remove
     * @return the updated cart
     */
    @Override
    public Cart removeItem(User user, Long cartItemId) {
        logger.info("Removing cart item ID: {} for user ID: {}", cartItemId, user.getId());
        Cart cart = getOrCreateCart(user);
        cart.getCartItems().removeIf(ci -> ci.getId() != null && ci.getId().equals(cartItemId));
        recalc(cart);
        return cartDao.update(cart);
    }

    /**
     * Clears all items from the user's cart.
     * 
     * @param user the user whose cart is to be cleared
     */
    @Override
    public void clearCart(User user) {
        logger.info("Clearing cart for user ID: {}", user.getId());
        Optional<Cart> opt = cartDao.findByUser(user);
        if (opt.isPresent()) {
            Cart cart = opt.get();
            cart.getCartItems().clear();
            cart.setTotalAmount(BigDecimal.ZERO);
            cartDao.update(cart);
        }
    }

    /**
     * Finds the cart associated with the given user.
     * 
     * @param user the user
     * @return an Optional containing the cart if found
     */
    @Override
    public Optional<Cart> findByUser(User user) {
        logger.debug("Finding cart for user ID: {}", user.getId());
        return cartDao.findByUser(user);
    }

    /**
     * Recalculates the total amount of the cart based on item prices and quantities.
     * 
     * @param cart the cart to recalculate
     */
    private void recalc(Cart cart) {
        logger.debug("Recalculating total amount for cart ID: {}", cart.getId());
        BigDecimal total = BigDecimal.ZERO;
        for (CartItem ci : cart.getCartItems()) {
            BigDecimal price = ci.getProduct().getPrice();
            total = total.add(price.multiply(new BigDecimal(ci.getQuantity())));
        }
        cart.setTotalAmount(total);
    }
}
