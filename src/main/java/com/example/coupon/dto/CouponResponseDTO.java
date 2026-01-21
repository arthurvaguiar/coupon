package com.example.coupon.dto;

import com.example.coupon.model.enums.CouponStatus;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

public class CouponResponseDTO {
    @Schema(description = "ID do cupom", example = "1")
    private Long id;

    @Schema(description = "Código do cupom", example = "ABC123")
    private String code;

    @Schema(description = "Descrição do cupom", example = "Desconto de verão")
    private String description;

    @Schema(description = "Valor do desconto", example = "1.5")
    private double discountValue;

    @Schema(description = "Data de expiração", example = "2030-01-01T00:00:00")
    private LocalDateTime expirationDate;

    @Schema(description = "Status atual do cupom", example = "ACTIVE")
    private CouponStatus status;

    @Schema(description = "Indica se o cupom está publicado", defaultValue = "false", example = "false")
    private boolean published;

    @Schema(description = "Indica se o cupom foi resgatado", defaultValue = "false", example = "false")
    private boolean redeemed;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public double getDiscountValue() {
        return discountValue;
    }

    public void setDiscountValue(double discountValue) {
        this.discountValue = discountValue;
    }

    public LocalDateTime getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(LocalDateTime expirationDate) {
        this.expirationDate = expirationDate;
    }

    public CouponStatus getStatus() {
        return status;
    }

    public void setStatus(CouponStatus status) {
        this.status = status;
    }

    public boolean isPublished() {
        return published;
    }

    public void setPublished(boolean published) {
        this.published = published;
    }

    public boolean isRedeemed() {
        return redeemed;
    }

    public void setRedeemed(boolean redeemed) {
        this.redeemed = redeemed;
    }
}
