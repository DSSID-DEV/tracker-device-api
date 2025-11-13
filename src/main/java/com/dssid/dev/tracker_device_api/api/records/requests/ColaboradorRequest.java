package com.dssid.dev.tracker_device_api.api.records.requests;

import jakarta.validation.constraints.NotBlank;

public record ColaboradorRequest(@NotBlank String nome, @NotBlank String cpf, @NotBlank String matricula, @NotBlank String cargo, @NotBlank String email) {
}
