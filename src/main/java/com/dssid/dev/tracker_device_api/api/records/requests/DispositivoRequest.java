package com.dssid.dev.tracker_device_api.api.records.requests;

import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.br.CPF;

public record DispositivoRequest(@NotBlank String imei, @NotBlank String numero, @CPF @NotBlank String cpf) {
}
