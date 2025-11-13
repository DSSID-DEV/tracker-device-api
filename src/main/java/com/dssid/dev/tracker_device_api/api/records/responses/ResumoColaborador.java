package com.dssid.dev.tracker_device_api.api.records.responses;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ResumoColaborador {
    private Long idColaborador;
    private String nome;
    private String matrcula;
    private String cargo;
    private String imei;
    private String numero;
}
