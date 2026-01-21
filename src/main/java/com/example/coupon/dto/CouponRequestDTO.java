package com.example.coupon.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public class CouponRequestDTO {

    @Schema(description = "Código do cupom (ex: ABC123)", example = "A@B#C-123")
    @NotBlank
    private String code;

    @Schema(description = "Descrição do cupom", example = "Desconto de verão")
    @NotBlank
    private String description;

    @Schema(description = "Valor do desconto (mínimo 0.5)", example = "1.5")
    @DecimalMin(value = "0.5", message = "O valor mínimo de desconto é 0.5")
    private double discountValue;

    @Schema(description = "Data de expiração do cupom", example = "2030-01-01T00:00:00")
    @FutureOrPresent(message = "A data de expiração deve ser no futuro ou presente")
    private LocalDateTime expirationDate;

    @Schema(description = "Indica se o cupom está publicado", defaultValue = "false", example = "false")
    private boolean published = false;

    public @NotBlank @Size(min = 6, max = 20) String getCode() {
        return code;
    }

    public void setCode(@NotBlank @Size(min = 6, max = 20) String code) {
        this.code = code;
    }

    public @NotBlank String getDescription() {
        return description;
    }

    public void setDescription(@NotBlank String description) {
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
}
