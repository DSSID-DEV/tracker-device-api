package com.dssid.dev.tracker_device_api.api.records.responses;

import com.dssid.dev.tracker_device_api.domain.enums.Permissao;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;


@Getter
@Setter
@NoArgsConstructor
public class UserResponse {
    private UUID idUser;
    private String username;
    private String password;
    private Permissao permissoes;
}
