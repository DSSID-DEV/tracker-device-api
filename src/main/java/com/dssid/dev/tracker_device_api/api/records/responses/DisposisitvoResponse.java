package com.dssid.dev.tracker_device_api.api.records.responses;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DisposisitvoResponse {
    private Long idDispositivo;
    private String imei;
    private String numero;
    private ResponseId colaborador;
}
