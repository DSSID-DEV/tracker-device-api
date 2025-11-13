package com.dssid.dev.tracker_device_api.api.records.responses;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ColaboradorResponse {
        private Long idColaborador;
        private String nome;
        private String cpf;
        private String matricula;
        private String email;
}
