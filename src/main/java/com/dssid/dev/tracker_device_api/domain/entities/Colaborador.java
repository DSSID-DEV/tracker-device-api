package com.dssid.dev.tracker_device_api.domain.entities;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "colaboradores")
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Colaborador {

    @Id
    @EqualsAndHashCode.Include
    @Column(name = "id_colaborador")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idColaborador;
    private String nome;
    private String cpf;
    private String matricula;
    private boolean ativo;
    private String cargo;

    @OneToOne
    @JoinColumn(name = "id_dispositivo", referencedColumnName = "id_dispositivo")
    private Dispositivo dispositivo;
}
