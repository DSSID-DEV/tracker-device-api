package com.dssid.dev.tracker_device_api.core.services;


import com.dssid.dev.tracker_device_api.api.assemblies.CoordenadasAssembler;
import com.dssid.dev.tracker_device_api.exceptions.RegistroInexistente;
import com.dssid.dev.tracker_device_api.api.records.requests.CoordenadaResquest;
import com.dssid.dev.tracker_device_api.api.records.responses.ResumoCoordenada;
import com.dssid.dev.tracker_device_api.core.repositories.ColaboradorRepository;
import com.dssid.dev.tracker_device_api.core.repositories.CorrdenadaRepository;
import com.dssid.dev.tracker_device_api.core.repositories.DispositivoRepository;
import com.dssid.dev.tracker_device_api.domain.entities.Colaborador;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CoordenadaService {

    @Autowired
    private CorrdenadaRepository repository;

    @Autowired
    private DispositivoRepository dispositivoRepository;

    @Autowired
    private ColaboradorRepository colaboradorRepository;

    @Autowired
    private CoordenadasAssembler assembler;

    public void registrarLocalizacao(CoordenadaResquest resquest) {

        var dispositivo = dispositivoRepository.findByImei(resquest.imei())
                .orElseThrow(() -> new RegistroInexistente("Dispositivo não encontrado na nossa base de dados com imei: " + resquest.imei()));

        var entity = assembler.toEntity(resquest);
        entity.setDispositivo(dispositivo);
        repository.save(entity);
        repository.flush();
    }


    public ResumoCoordenada buscarCoordenadasDoColaborador(Colaborador colaborador) {

        var coordenadas = repository
                .findByDispositivoIdDispositivo(colaborador
                        .getDispositivo()
                        .getIdDispositivo());


        return assembler.toResumoCoordendas(colaborador, coordenadas);
    }

    public List<ResumoCoordenada> buscarCoordenadasDosColaboradors() {
        List<ResumoCoordenada> resumoCoordenadas = new ArrayList<>();
        var colaboradores = colaboradorRepository.findAll();

        colaboradores.forEach(colaborador -> {
            var coordenadas = repository
                    .findByDispositivoIdDispositivo(colaborador.getDispositivo().getIdDispositivo());
            var resumoCoordenada = assembler.toResumoCoordendas(colaborador, coordenadas);
            resumoCoordenadas.add(resumoCoordenada);
        });
        return resumoCoordenadas;
    }

    public ResumoCoordenada buscarUltimasCoordenadasDoColaborador(Colaborador colaborador) {
        var coordenadas = repository
                .buscarUltimasCoordenadasDoColaborador(colaborador
                        .getDispositivo()
                        .getIdDispositivo());


        return assembler.toResumoCoordendas(colaborador, coordenadas);
    }

    public List<ResumoCoordenada> buscarUltimasCoordenadasDosColaboradors() {
        List<ResumoCoordenada> resumoCoordenadas = new ArrayList<>();
        var colaboradores = colaboradorRepository.findAll();

        colaboradores.forEach(colaborador -> {
            var coordenadas = repository
                    .buscarUltimasCoordenadasDoColaborador(colaborador.getDispositivo().getIdDispositivo());
            var resumoCoordenada = assembler.toResumoCoordendas(colaborador, coordenadas);
            resumoCoordenadas.add(resumoCoordenada);
        });
        return resumoCoordenadas;
    }
}
