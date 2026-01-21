package com.example.coupon.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CouponCodeTest {
    @Test
    void testNormalizeCodeAndKeepSixCharacters() {
        CouponCode code = new CouponCode("A@B#C-123");
        assertEquals("ABC123", code.getValue());
    }

    @Test
    void testThrowExceptionIfCodeIsTooShortAfterNormalization() {
        assertThrows(IllegalArgumentException.class, () -> new CouponCode("A!@"));
    }
}
