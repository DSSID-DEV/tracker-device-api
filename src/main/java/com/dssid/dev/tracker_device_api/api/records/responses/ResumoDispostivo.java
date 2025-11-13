package com.dssid.dev.tracker_device_api.api.records.responses;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ResumoDispostivo{
    private Long idDispositivo;
    private String imei;
    private String numero;

}
