package com.example.coupon.service;

import com.example.coupon.dto.CouponRequestDTO;
import com.example.coupon.dto.CouponResponseDTO;
import com.example.coupon.mapper.CouponMapper;
import com.example.coupon.model.Coupon;
import com.example.coupon.model.CouponCode;
import com.example.coupon.model.CouponPolicy;
import com.example.coupon.model.enums.CouponStatus;
import com.example.coupon.repository.CouponRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class CouponService {
    private final CouponRepository repository;

    public CouponService(CouponRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public CouponResponseDTO createCoupon(CouponRequestDTO couponRequestDTO) {
        Coupon coupon = CouponMapper.toEntity(couponRequestDTO);
        coupon.setCode(new CouponCode(coupon.getCode()).getValue());

        CouponPolicy.validateCreation(coupon);

        coupon.setStatus(CouponStatus.ACTIVE);

        Coupon saved = repository.save(coupon);
        return CouponMapper.toDto(saved);
    }

    @Transactional
    public void deleteCoupon(Long id) {
        Coupon coupon = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Coupon not found"));
        CouponPolicy.validateDeletion(coupon);
        coupon.setDeletedAt(LocalDateTime.now());
        coupon.setStatus(CouponStatus.DELETED);
        repository.save(coupon);
    }
    @Transactional(readOnly = true)
    public CouponResponseDTO getCoupon(Long id) {
        Coupon coupon = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Coupon not found"));
        return CouponMapper.toDto(coupon);
    }
}
