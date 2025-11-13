package com.dssid.dev.tracker_device_api.api.records.requests;

import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.br.CPF;

import java.util.List;


public record UserRequest(@NotBlank String nome, @CPF @NotBlank String cpf, @NotBlank String matricula, @NotBlank String password, List<String> credenciais) {
}
