package com.example.coupon.model;

import java.time.LocalDateTime;

public final class CouponPolicy {

    private CouponPolicy() {
    }

    public static void validateCreation(Coupon coupon) {
        if (coupon.getDiscountValue() < 0.5) {
            throw new IllegalArgumentException("Discount must be at least 0.5");
        }
        if (coupon.getExpirationDate().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Expiration date cannot be in the past");
        }
    }

    public static void validateDeletion(Coupon coupon) {
        if (coupon.getDeletedAt() != null) {
            throw new IllegalStateException("Coupon already deleted");
        }
    }
}
