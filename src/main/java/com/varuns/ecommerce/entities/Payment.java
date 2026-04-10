package com.varuns.ecommerce.entities;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Payment extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "payment_method")
    private String paymentMethod;

    @Column(name = "amount", precision = 10, scale = 2)
    private BigDecimal amount;

    @Column(name = "payment_status")
    private String paymentStatus;

    @Column(name = "paid_at")
    private LocalDateTime paidAt;

    @OneToOne
    @JoinColumn(name = "order_id")
    private Order order;

    @Override
    public String generateResourceId() {
        // Use Order + Payment Method for uniqueness
        String input = "";
        if (this.getOrder() != null) {
            input = "order:" + this.getOrder().getId() + "-" + this.getPaymentMethod();
        } else {
            input = "payment-" + System.currentTimeMillis();
        }
        return HashUtil.generateHashString(this.getClass(), input);
    }
}