package com.yash.pcms.model;

import javax.persistence.*;
import javax.validation.constraints.Min;

@Entity
@Table(name = "cart_items")
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Product product;

    @Min(1)
    private Integer quantity;

    @ManyToOne
    private Cart cart;

    // getters and setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id= id;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product= product;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity= quantity;
    }

    public Cart getCart() {
        return cart;
    }

    public void setCart(Cart cart) {
        this.cart= cart;
    }
}
