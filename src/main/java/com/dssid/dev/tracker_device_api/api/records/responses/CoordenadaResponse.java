package com.dssid.dev.tracker_device_api.api.records.responses;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;


@Getter
@Setter
@NoArgsConstructor
public class CoordenadaResponse{
    private UUID idCoordenada;
    private BigDecimal latitude;
    private BigDecimal longitude;
    private BigDecimal altitude;
    private LocalDateTime registradoEm;
}
