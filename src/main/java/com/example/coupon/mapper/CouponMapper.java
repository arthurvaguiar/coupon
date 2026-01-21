package com.example.coupon.mapper;

import com.example.coupon.dto.CouponRequestDTO;
import com.example.coupon.dto.CouponResponseDTO;
import com.example.coupon.model.Coupon;
import com.example.coupon.model.enums.CouponStatus;

import java.time.LocalDateTime;

public class CouponMapper {

    public static Coupon toEntity(CouponRequestDTO dto) {
        Coupon coupon = new Coupon();
        coupon.setCode(dto.getCode());
        coupon.setDescription(dto.getDescription());
        coupon.setDiscountValue(dto.getDiscountValue());
        coupon.setExpirationDate(dto.getExpirationDate());
        coupon.setPublished(dto.isPublished());
        coupon.setRedeemed(false);
        coupon.setStatus(CouponStatus.ACTIVE);
        return coupon;
    }

    public static CouponResponseDTO toDto(Coupon coupon) {
        CouponResponseDTO dto = new CouponResponseDTO();
        dto.setId(coupon.getId());
        dto.setCode(coupon.getCode());
        dto.setDescription(coupon.getDescription());
        dto.setDiscountValue(coupon.getDiscountValue());
        dto.setExpirationDate(coupon.getExpirationDate());
        dto.setPublished(coupon.isPublished());
        dto.setStatus(resolveStatus(coupon));
        return dto;
    }

    private static CouponStatus resolveStatus(Coupon coupon) {
        if (coupon.getDeletedAt() != null) {
            return CouponStatus.DELETED;
        }
        if (coupon.getExpirationDate().isBefore(LocalDateTime.now())) {
            return CouponStatus.INACTIVE;
        }
        return CouponStatus.ACTIVE;
    }
}
