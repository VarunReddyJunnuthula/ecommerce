package com.varuns.ecommerce.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "cart_items")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartItem extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "quantity", nullable = false)
    private int quantity;

    @ManyToOne
    @JoinColumn(name = "cart_id")
    private Cart cart;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    @Override
    public String generateResourceId() {
        // Using combination of Cart and Product for uniqueness
        String input = "";
        if (this.getCart() != null && this.getProduct() != null) {
            input = "cart:" + this.getCart().getId() + "-product:" + this.getProduct().getId();
        } else {
            input = "cart item-" + System.currentTimeMillis();
        }
        return HashUtil.generateHashString(this.getClass(), input);
    }
}