package com.dssid.dev.tracker_device_api.api.controllers;


import com.dssid.dev.tracker_device_api.api.records.requests.DispositivoRequest;
import com.dssid.dev.tracker_device_api.api.records.responses.DisposisitvoResponse;
import com.dssid.dev.tracker_device_api.api.records.responses.ResumoDispostivo;
import com.dssid.dev.tracker_device_api.core.services.DispositivoService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/dispositivos",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE)
@AllArgsConstructor
public class DispositivoController {

    private DispositivoService service;

    @PostMapping
    public ResponseEntity<DisposisitvoResponse> salvar(@RequestBody DispositivoRequest dispositivo) {
        var response = service.salvarDispositivo(dispositivo);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    @GetMapping("/{imei}")
    public ResponseEntity<DisposisitvoResponse> buscarPorImei(@PathVariable("imei") String imei) {
        return ResponseEntity.ok(service.buscarPorImei(imei));
    }

    @GetMapping("/{idDispositivo}")
    public ResponseEntity<DisposisitvoResponse> buscarPorIdDispositivo(@PathVariable("idDispositivo") Long idDispositivo) {
        return ResponseEntity.ok(service.buscarPorIdDispositivo(idDispositivo));
    }

    @GetMapping("/em-uso")
    public ResponseEntity<List<DisposisitvoResponse>> listarTodosOsDispositivosEmUso(){
        var dispositivosEmUso = service.listarTodosOsDispositivosEmUso();
        if(dispositivosEmUso.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(dispositivosEmUso);
    }

    @GetMapping("/disponiveis")
    public ResponseEntity<List<ResumoDispostivo>> listarDispositivosDisponiveis() {
        var disponiveis = service.listarDispositivosDisponiveis();
        if(disponiveis.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(disponiveis);
    }

    @DeleteMapping("/{idDispositivo}")
    public ResponseEntity<Void> delete(@PathVariable("idDispositivo") Long idDispositivo) {
        service.delete(idDispositivo);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{imei}")
    public ResponseEntity<Void> delete(@PathVariable("imei") String imei) {
        service.delete(imei);
        return ResponseEntity.noContent().build();
    }

}
