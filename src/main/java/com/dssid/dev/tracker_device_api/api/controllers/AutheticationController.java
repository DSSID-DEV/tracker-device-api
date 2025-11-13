package com.dssid.dev.tracker_device_api.api.controllers;


import com.dssid.dev.tracker_device_api.api.assemblies.UserAssembler;
import com.dssid.dev.tracker_device_api.api.records.requests.Autenticacao;
import com.dssid.dev.tracker_device_api.api.records.responses.AutenticadoResponse;
import com.dssid.dev.tracker_device_api.api.records.responses.UserResponse;
import com.dssid.dev.tracker_device_api.core.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/auth",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE)
public class AutheticationController {

    @Autowired
    private UserRepository repository;

    @Autowired
    private UserAssembler assembler;

    @PostMapping
    public ResponseEntity<AutenticadoResponse> login(@RequestBody Autenticacao autenticacao) {
        var user = repository.findByUserNameAndPassword(autenticacao.username(), autenticacao.password())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        return ResponseEntity.ok(assembler.convertToAutenticadoResponse(user));
    }
}
