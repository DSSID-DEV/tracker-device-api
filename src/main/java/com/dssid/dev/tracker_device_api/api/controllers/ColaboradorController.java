package com.dssid.dev.tracker_device_api.api.controllers;


import com.dssid.dev.tracker_device_api.exceptions.ContemRegistroException;
import com.dssid.dev.tracker_device_api.api.records.responses.ResumoColaborador;
import com.dssid.dev.tracker_device_api.api.records.requests.ColaboradorRequest;
import com.dssid.dev.tracker_device_api.api.records.responses.ColaboradorResponse;
import com.dssid.dev.tracker_device_api.core.repositories.ColaboradorRepository;
import com.dssid.dev.tracker_device_api.core.services.ColaboradorService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/colaboradores",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class ColaboradorController {

    private ColaboradorService service;
    private ColaboradorRepository repository;


    @PostMapping
    public ResponseEntity<ColaboradorResponse> salvar(@RequestBody ColaboradorRequest colaborador) {
        if(repository.existsByCpf(colaborador.cpf()))
            throw new ContemRegistroException("Já consta em nossa base de dados colaborador com o CPF: "+ colaborador.cpf());

        return ResponseEntity.status(HttpStatus.CREATED).body(service.salvar(colaborador));
    }

    @PutMapping("/{idColaborador}")
    public ResponseEntity<ColaboradorResponse> altualizarComId(@PathVariable("idColaborador") Long idColaborador, @RequestBody ColaboradorRequest colaborador) {

        return ResponseEntity.status(HttpStatus.OK).body(service.atualizarComId(idColaborador, colaborador));
    }

    @PutMapping("/{cpf}")
    public ResponseEntity<ColaboradorResponse> altualizarComCpf(@PathVariable("cpf") String cpf, @RequestBody ColaboradorRequest colaborador) {
        return ResponseEntity.status(HttpStatus.OK).body(service.atualizarComCpf(cpf, colaborador));
    }

    @PatchMapping("/ativar/{cpf}")
    public ResponseEntity<Object> rativarColaborador(@PathVariable("cpf") String cpf) {
        var response = service.reativarColaborador(cpf) ? "Colaborador reativado com sucesso" : "Não foi possível reativar o colaborador de cpf: ".concat(cpf);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PatchMapping("/desativar/{cpf}")
    public ResponseEntity<Object> desativarColaborador(@PathVariable("cpf") String cpf) {
        var response = service.desativarColaborador(cpf) ? "Colaborador desativado com sucesso" : "Não foi possível desativar o colaborador de cpf: ".concat(cpf);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping
    public ResponseEntity<List<ResumoColaborador>> listarTodosColaboradores() {
        var colaboradores = service.listarTodosColaboradores();
        if (colaboradores.isEmpty()) return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        return ResponseEntity.ok(colaboradores);
    }

    @GetMapping("/do")
    public ResponseEntity<List<ResumoColaborador>> buscarColaboradoresPorFiltro(@RequestParam("filtro") String Filtro) {
        var colaboradores = service.buscarColaboradoresPorFiltro(Filtro);
        if (colaboradores.isEmpty()) return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        return ResponseEntity.ok(colaboradores);
    }

}
