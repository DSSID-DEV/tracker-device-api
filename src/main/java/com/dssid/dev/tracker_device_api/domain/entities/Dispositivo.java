package com.dssid.dev.tracker_device_api.domain.entities;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "dispositivos")
public class Dispositivo {

    @Id
    @EqualsAndHashCode.Include
    @Column(name = "id_dispositivo")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idDispositivo;

    private String imei;
    private String numero;
}
