package com.dssid.dev.tracker_device_api.core.services;


import com.dssid.dev.tracker_device_api.api.assemblies.UserAssembler;
import com.dssid.dev.tracker_device_api.api.records.requests.UserRequest;
import com.dssid.dev.tracker_device_api.api.records.responses.UserResponse;
import com.dssid.dev.tracker_device_api.core.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    @Autowired
    private UserAssembler assembler;

    public UserResponse salvar(UserRequest user) {
        return new UserResponse();
    }

    public List<UserResponse> listarTodosUsuarios() {
        return repository.findAll().stream()
                .map(user -> assembler.convertToUserResponse(user))
                .toList();
    }
}
