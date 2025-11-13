package com.dssid.dev.tracker_device_api.api.records.requests;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record CoordenadaResquest(
        @NotBlank
        String imei,
        @NotNull
        BigDecimal latitude,
        @NotNull
        BigDecimal longitude,
        @NotNull
        BigDecimal altitude,
        @NotNull
        LocalDateTime registradoEm) {
}
