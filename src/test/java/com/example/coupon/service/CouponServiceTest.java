package com.example.coupon.service;

import com.example.coupon.dto.CouponRequestDTO;
import com.example.coupon.model.Coupon;
import com.example.coupon.model.enums.CouponStatus;
import com.example.coupon.repository.CouponRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CouponServiceTest {
    @Mock
    CouponRepository repository;

    @InjectMocks
    CouponService service;


    @Test
    void testCreateCouponWithNormalizedCode() {
        CouponRequestDTO dto = createCouponDTO();
        when(repository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
        var response = service.createCoupon(dto);
        assertEquals("ABC123", response.getCode(), "Coupon code test be normalized and persisted correctly");
        assertEquals(CouponStatus.ACTIVE, response.getStatus(), "Coupon test be created with ACTIVE status");
    }

    @Test
    void testSoftDeleteCoupon() {
        Coupon coupon = new Coupon();
        coupon.setId(1L);
        coupon.setDeletedAt(null);
        when(repository.findById(1L)).thenReturn(Optional.of(coupon));
        when(repository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
        service.deleteCoupon(1L);
        assertNotNull(coupon.getDeletedAt(), "DeletedAt timestamp test be set after soft delete");
        assertEquals(CouponStatus.DELETED, coupon.getStatus(), "Coupon test be deleted");
    }

    @Test
    void testFailWhenDiscountBelowMinimum() {
        CouponRequestDTO dto = createCouponDTO();
        dto.setDiscountValue(0.4);
        assertThrows(IllegalArgumentException.class, () -> service.createCoupon(dto));
    }

    @Test
    void testThrowWhenDeletingNonExistingCoupon() {
        when(repository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> service.deleteCoupon(99L));
    }


    private CouponRequestDTO createCouponDTO() {
        CouponRequestDTO dto = new CouponRequestDTO();
        dto.setCode("A@B#C-123");
        dto.setDescription("Test");
        dto.setDiscountValue(1.0);
        dto.setExpirationDate(LocalDateTime.now().plusDays(1));
        dto.setPublished(true);
        return dto;
    }
}
