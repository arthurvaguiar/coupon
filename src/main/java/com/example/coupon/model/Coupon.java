package com.example.coupon.model;

import com.example.coupon.model.enums.CouponStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.FutureOrPresent;

import java.time.LocalDateTime;

@Entity
@Table(name = "coupon")
public class Coupon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 6, unique = true)
    private String code;

    @Column(nullable = false)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CouponStatus status;

    @Column(nullable = false)
    private boolean redeemed = false;

    @DecimalMin(value = "0.5", message = "Discount must be at least 0.5")
    @Column(nullable = false)
    private Double discountValue;

    @FutureOrPresent(message = "Expiration date cannot be in the past")
    @Column(nullable = false)
    private LocalDateTime expirationDate;

    @Column(nullable = false)
    private boolean published;

    private LocalDateTime deletedAt;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public @DecimalMin(value = "0.5", message = "Discount must be at least 0.5") Double getDiscountValue() {
        return discountValue;
    }

    public void setDiscountValue(@DecimalMin(value = "0.5", message = "Discount must be at least 0.5") Double discountValue) {
        this.discountValue = discountValue;
    }

    public @FutureOrPresent(message = "Expiration date cannot be in the past") LocalDateTime getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(@FutureOrPresent(message = "Expiration date cannot be in the past") LocalDateTime expirationDate) {
        this.expirationDate = expirationDate;
    }

    public boolean isPublished() {
        return published;
    }

    public void setPublished(boolean published) {
        this.published = published;
    }

    public LocalDateTime getDeletedAt() {
        return deletedAt;
    }

    public void setDeletedAt(LocalDateTime deletedAt) {
        this.deletedAt = deletedAt;
    }

    public CouponStatus getStatus() {
        return status;
    }

    public void setStatus(CouponStatus status) {
        this.status = status;
    }

    public boolean isRedeemed() {
        return redeemed;
    }

    public void setRedeemed(boolean redeemed) {
        this.redeemed = redeemed;
    }
}
