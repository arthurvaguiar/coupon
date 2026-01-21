package com.example.coupon.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertThrows;

class CouponPolicyTest {

    @Test
    void shouldRejectCouponWithDiscountBelowMinimum() {
        Coupon coupon = new Coupon();
        coupon.setDiscountValue(0.4);
        coupon.setExpirationDate(LocalDateTime.now().plusDays(1));
        assertThrows(IllegalArgumentException.class, () -> CouponPolicy.validateCreation(coupon));
    }

    @Test
    void shouldRejectCouponWithPastExpirationDate() {
        Coupon coupon = new Coupon();
        coupon.setDiscountValue(1.0);
        coupon.setExpirationDate(LocalDateTime.now().minusDays(1));
        assertThrows(IllegalArgumentException.class, () -> CouponPolicy.validateCreation(coupon));
    }

    @Test
    void shouldRejectAlreadyDeletedCoupon() {
        Coupon coupon = new Coupon();
        coupon.setDeletedAt(LocalDateTime.now());
        assertThrows(IllegalStateException.class, () -> CouponPolicy.validateDeletion(coupon));
    }
}
