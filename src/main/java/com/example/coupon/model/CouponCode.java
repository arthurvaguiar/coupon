package com.example.coupon.model;

import java.util.regex.Pattern;

public class CouponCode {

    private static final int COUPON_CODE_LENGTH = 6;

    private static final Pattern NON_ALPHANUMERIC_PATTERN =
            Pattern.compile("[^\\p{L}\\p{N}]");

    private final String value;

    public CouponCode(String rawCode) {
        String normalized;
        normalized = NON_ALPHANUMERIC_PATTERN.matcher(rawCode).replaceAll("");

        if (normalized.length() > COUPON_CODE_LENGTH) {
            normalized = normalized.substring(0, COUPON_CODE_LENGTH);
        }
        if (normalized.length() < COUPON_CODE_LENGTH) {
            throw new IllegalArgumentException(
                    "Code must have exactly " +
                            COUPON_CODE_LENGTH + " " +
                            "characters after normalization"
            );
        }
        this.value = normalized;
    }

    public String getValue() {
        return value;
    }
}
