package com.dssid.dev.tracker_device_api.api.records.responses;

import lombok.*;

import java.util.List;


@Getter
@Setter
@Builder
@Data
public class ResumoCoordenada{
        private String nome;
        private String matricula;
        private String cargo;
        private String imei;
        private String numero;
        private List<CoordenadaResponse> coordenadas;
}
