package com.example.coupon.resource;

import com.example.coupon.dto.CouponRequestDTO;
import com.example.coupon.dto.CouponResponseDTO;
import com.example.coupon.service.CouponService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/coupons")
public class CouponResource {

    private final CouponService service;

    public CouponResource(CouponService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CouponResponseDTO> create(@RequestBody CouponRequestDTO coupon) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createCoupon(coupon));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteCoupon(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CouponResponseDTO> get(@PathVariable Long id) {
        return ResponseEntity.ok(service.getCoupon(id));
    }
}
