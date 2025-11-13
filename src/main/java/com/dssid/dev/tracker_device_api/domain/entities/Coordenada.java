package com.dssid.dev.tracker_device_api.domain.entities;


import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "coordenadas")
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Coordenada {

    @Id
    @EqualsAndHashCode.Include
    @Column(name = "id_coordenada")
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID idCoordenada;

    private BigDecimal latitude;
    private BigDecimal longitude;
    private BigDecimal altitude;

    @Column(name = "registrado_em")
    private LocalDateTime registradoEm;

    @ManyToOne
    @JoinColumn(name = "id_dispositivo", referencedColumnName = "id_dispositivo", nullable = false)
    private Dispositivo dispositivo;
}
