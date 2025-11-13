package com.dssid.dev.tracker_device_api.api.records.requests;

import jakarta.validation.constraints.NotBlank;

public record Autenticacao(@NotBlank String username, @NotBlank String password) {
}
