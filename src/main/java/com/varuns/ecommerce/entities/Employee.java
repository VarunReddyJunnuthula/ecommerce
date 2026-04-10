package com.varuns.ecommerce.entities;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "employees")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employee extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "email", unique = true)
    private String email;

    @Column(name = "role")
    private String role;

    @Column(name = "salary", precision = 10, scale = 2)
    private BigDecimal salary;

    @OneToMany(mappedBy = "employee")
    private List<Product> products = new ArrayList<>();

    @Override
    public String generateResourceId() {
        return HashUtil.generateHashString(this.getClass(), this.getEmail());
    }
}