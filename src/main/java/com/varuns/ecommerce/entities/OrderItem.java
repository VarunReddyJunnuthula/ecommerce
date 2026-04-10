package com.varuns.ecommerce.entities;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "order_items")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderItem extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "quantity", nullable = false)
    private int quantity;

    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    @Override
    public String generateResourceId() {
        // Combine Order and Product for uniqueness
        String input = "";
        if (this.getOrder() != null && this.getProduct() != null) {
            input = "order:" + this.getOrder().getId() + "-product:" + this.getProduct().getId();
        } else {
            input = "orderitem-" + System.currentTimeMillis();
        }
        return HashUtil.generateHashString(this.getClass(), input);
    }
}