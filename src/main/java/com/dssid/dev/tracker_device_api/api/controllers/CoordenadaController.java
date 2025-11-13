package com.dssid.dev.tracker_device_api.api.controllers;


import com.dssid.dev.tracker_device_api.exceptions.RegistroInexistente;
import com.dssid.dev.tracker_device_api.api.records.requests.CoordenadaResquest;
import com.dssid.dev.tracker_device_api.api.records.responses.ResumoCoordenada;
import com.dssid.dev.tracker_device_api.core.repositories.ColaboradorRepository;
import com.dssid.dev.tracker_device_api.core.services.CoordenadaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/coordenadas",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE)

public class CoordenadaController {
    @Autowired
    private CoordenadaService service;
    @Autowired
    private ColaboradorRepository colaboradorRepository;

    @PostMapping
    public ResponseEntity<?> registrarLocalizacao(@RequestBody CoordenadaResquest coordenadaResquest) {
        service.registrarLocalizacao(coordenadaResquest);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/do/colaborador/{filtro}")
    public ResponseEntity<ResumoCoordenada> buscarCoordenadasDoColaborador(@PathVariable("filtro") String filtro) {
        var colaborador = colaboradorRepository.buscarColaboradorPorFiltro(filtro)
                .orElseThrow(() -> new RegistroInexistente("Colaborador não encontrado na nossa base de dados com o dado informado"));

        var resumoCoordenada = service.buscarCoordenadasDoColaborador(colaborador);

        return ResponseEntity.ok(resumoCoordenada);
    }

    @GetMapping
    public ResponseEntity<List<ResumoCoordenada>> buscarCoordenadasDosColaboradors() {

        var resumoDasCoordenadasDosColaboradores = service.buscarCoordenadasDosColaboradors();

        if(resumoDasCoordenadasDosColaboradores.isEmpty()) return ResponseEntity.noContent().build();

        return ResponseEntity.ok(resumoDasCoordenadasDosColaboradores);
    }

    @GetMapping("/ultimas-registradas/do/colaborador/{filtro}")
    public ResponseEntity<ResumoCoordenada> buscarUltimasCoordenadasDoColaborador(@PathVariable("filtro") String filtro) {

        var colaborador = colaboradorRepository.buscarColaboradorPorFiltro(filtro)
                .orElseThrow(() -> new RegistroInexistente("Colaborador não encontrado na nossa base de dados com o dado informado"));

        var resumoCoordenada = service.buscarUltimasCoordenadasDoColaborador(colaborador);

        return ResponseEntity.ok(resumoCoordenada);
    }

    @GetMapping("/ultimas-registradas")
    public ResponseEntity<List<ResumoCoordenada>> buscarUltimasCoordenadasDosColaboradors() {

        var resumoDasCoordenadasDosColaboradores = service.buscarUltimasCoordenadasDosColaboradors();

        if(resumoDasCoordenadasDosColaboradores.isEmpty()) return ResponseEntity.noContent().build();

        return ResponseEntity.ok(resumoDasCoordenadasDosColaboradores);
    }
}
