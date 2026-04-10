package com.varuns.ecommerce.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@MappedSuperclass
@Data
public abstract class BaseEntity {

    @Column(name = "resource_id", unique = true, nullable = false, length = 36)
    private String resourceId;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    public void onPersist() {
        if (this.resourceId == null || this.resourceId.isBlank()) {
            this.resourceId = generateResourceId();
        }
        if (this.createdAt == null) {
            this.createdAt = LocalDateTime.now();
        }
    }

    public String generateResourceId() {
        return java.util.UUID.randomUUID().toString();
    }
}