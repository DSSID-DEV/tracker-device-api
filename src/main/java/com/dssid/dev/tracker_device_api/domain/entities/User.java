package com.dssid.dev.tracker_device_api.domain.entities;


import com.dssid.dev.tracker_device_api.domain.enums.Permissao;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "users")
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class User {


    @Id
    @EqualsAndHashCode.Include
    @Column(name = "id_user")
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID idUser;

    private String username;
    private String password;
    private String oldPassword;

    @Enumerated(EnumType.STRING)
    private Permissao permissoes;
}
