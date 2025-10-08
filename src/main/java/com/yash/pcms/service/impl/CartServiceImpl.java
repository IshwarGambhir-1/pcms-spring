package com.yash.pcms.service.impl;

import java.math.BigDecimal;
import java.util.Optional;

import org.springframework.transaction.annotation.Transactional;

import com.yash.pcms.dao.CartDao;
import com.yash.pcms.dao.ProductDao;
import com.yash.pcms.dao.UserDao;
import com.yash.pcms.model.Cart;
import com.yash.pcms.model.CartItem;
import com.yash.pcms.model.Product;
import com.yash.pcms.model.User;
import com.yash.pcms.service.CartService;

@Transactional
public class CartServiceImpl implements CartService {

    private final CartDao cartDao;
    private final ProductDao productDao;
    private final UserDao userDao;

    public CartServiceImpl(CartDao cartDao, ProductDao productDao, UserDao userDao) {
        this.cartDao= cartDao;
        this.productDao= productDao;
        this.userDao= userDao;
    }

    @Override
    public Cart getOrCreateCart(User user) {
        Optional<Cart> opt = cartDao.findByUser(user);
        if (opt.isPresent()) return opt.get();
        Cart cart = new Cart();
        cart.setUser(user);
        cart.setTotalAmount(BigDecimal.ZERO);
        return cartDao.save(cart);
    }

    @Override
    public Cart addToCart(User user, Long productId, int qty) {
        Cart cart = getOrCreateCart(user);
        Optional<Product> pOpt = productDao.findById(productId);
        if (!pOpt.isPresent()) throw new RuntimeException("Product not found");
        Product product = pOpt.get();
        boolean found=false;
        for (CartItem ci : cart.getCartItems()) {
            if (ci.getProduct().getId().equals(productId)) {
                ci.setQuantity(ci.getQuantity()+qty);
                found=true;
                break;
            }
        }
        if (!found) {
            CartItem ci = new CartItem();
            ci.setProduct(product);
            ci.setQuantity(qty);
            ci.setCart(cart);
            cart.getCartItems().add(ci);
        }
        recalc(cart);
        return cartDao.update(cart);
    }

    @Override
    public Cart updateItemQuantity(User user, Long cartItemId, int qty) {
        Cart cart = getOrCreateCart(user);
        cart.getCartItems().removeIf(item -> {
            if (item.getId()!=null && item.getId().equals(cartItemId)) {
                return qty <= 0;
            }
            return false;
        });
        cart.getCartItems().forEach(item -> {
            if (item.getId()!=null && item.getId().equals(cartItemId)) {
                item.setQuantity(qty);
            }
        });
        recalc(cart);
        return cartDao.update(cart);
    }

    @Override
    public Cart removeItem(User user, Long cartItemId) {
        Cart cart = getOrCreateCart(user);
        cart.getCartItems().removeIf(ci -> ci.getId()!=null && ci.getId().equals(cartItemId));
        recalc(cart);
        return cartDao.update(cart);
    }

    @Override
    public void clearCart(User user) {
        Optional<Cart> opt = cartDao.findByUser(user);
        if (opt.isPresent()) {
            Cart cart = opt.get();
            cart.getCartItems().clear();
            cart.setTotalAmount(BigDecimal.ZERO);
            cartDao.update(cart);
        }
    }

    @Override
    public Optional<Cart> findByUser(User user) {
        return cartDao.findByUser(user);
    }

    private void recalc(Cart cart) {
        BigDecimal total = BigDecimal.ZERO;
        for (CartItem ci : cart.getCartItems()) {
            BigDecimal price = ci.getProduct().getPrice();
            total = total.add(price.multiply(new BigDecimal(ci.getQuantity())));
        }
        cart.setTotalAmount(total);
    }
}
