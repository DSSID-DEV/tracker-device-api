package com.dssid.dev.tracker_device_api.api.controllers;

import com.dssid.dev.tracker_device_api.api.records.requests.UserRequest;
import com.dssid.dev.tracker_device_api.api.records.responses.UserResponse;
import com.dssid.dev.tracker_device_api.core.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/users",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE)
public class UserController {

    @Autowired
    private UserService service;

    @PostMapping
    public ResponseEntity<UserResponse> salvar(@RequestBody UserRequest user) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.salvar(user));
    }

    @GetMapping
    public ResponseEntity<List<UserResponse>> listarTodosUsuarios() {
        var users = service.listarTodosUsuarios();
        if(users.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(users);
    }
}
