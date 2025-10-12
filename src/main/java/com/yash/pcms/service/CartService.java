package com.yash.pcms.service;

import com.yash.pcms.model.Cart;
import com.yash.pcms.model.User;
import java.util.Optional;

/**
 * Service interface for managing shopping cart operations.
 * Provides methods to create, update, and retrieve cart data for a user.
 * 
 * @author Ishwar G
 */
public interface CartService {

    /**
     * Retrieves the cart for the given user, or creates a new one if it doesn't exist.
     * 
     * @param user the user whose cart is to be retrieved or created
     * @return the user's cart
     */
    Cart getOrCreateCart(User user);

    /**
     * Adds a product to the user's cart with the specified quantity.
     * 
     * @param user the user whose cart is being updated
     * @param productId the ID of the product to add
     * @param qty the quantity to add
     * @return the updated cart
     */
    Cart addToCart(User user, Long productId, int qty);

    /**
     * Updates the quantity of a specific cart item for the user.
     * 
     * @param user the user whose cart is being updated
     * @param cartItemId the ID of the cart item to update
     * @param qty the new quantity
     * @return the updated cart
     */
    Cart updateItemQuantity(User user, Long cartItemId, int qty);

    /**
     * Removes a specific item from the user's cart.
     * 
     * @param user the user whose cart is being updated
     * @param cartItemId the ID of the cart item to remove
     * @return the updated cart
     */
    Cart removeItem(User user, Long cartItemId);

    /**
     * Clears all items from the user's cart.
     * 
     * @param user the user whose cart is to be cleared
     */
    void clearCart(User user);

    /**
     * Finds the cart associated with the given user.
     * 
     * @param user the user whose cart is being retrieved
     * @return an Optional containing the cart if found
     */
    Optional<Cart> findByUser(User user);
}
