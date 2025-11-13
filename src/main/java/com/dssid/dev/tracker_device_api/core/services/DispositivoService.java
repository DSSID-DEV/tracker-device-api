package com.dssid.dev.tracker_device_api.core.services;


import com.dssid.dev.tracker_device_api.api.assemblies.DispositivoAssemble;
import com.dssid.dev.tracker_device_api.exceptions.RegistroInexistente;
import com.dssid.dev.tracker_device_api.api.records.requests.DispositivoRequest;
import com.dssid.dev.tracker_device_api.api.records.responses.DisposisitvoResponse;
import com.dssid.dev.tracker_device_api.api.records.responses.ResumoDispostivo;
import com.dssid.dev.tracker_device_api.core.repositories.ColaboradorRepository;
import com.dssid.dev.tracker_device_api.core.repositories.DispositivoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DispositivoService {

    private DispositivoRepository repository;

    private ColaboradorRepository colaboradorRepository;

    private DispositivoAssemble assemble;

    public DisposisitvoResponse salvarDispositivo(DispositivoRequest dispositivo) {

        var colaborardor = colaboradorRepository.buscarColaboradorPorFiltro(dispositivo.cpf())
                .orElseThrow(() -> new RegistroInexistente("Não localizamos em nossa base de dados nenhum colaborador com o CPF: " + dispositivo.cpf()));

        var entity = assemble.convertToEntity(dispositivo);

        colaborardor.setDispositivo(entity);
        repository.flush();

        return assemble.convertToDispositivoResponse(colaborardor);
    }

    public DisposisitvoResponse buscarPorImei(String imei) {
        var colaborador = colaboradorRepository.buscarColaboradorEmPosseDoDispositivo(imei)
                .orElseThrow(() -> new RegistroInexistente("Não há dispositivo registrado em nossa base de dados com este imei: " +imei));

        return assemble.convertToDispositivoResponse(colaborador);
    }

    public DisposisitvoResponse buscarPorIdDispositivo(Long idDispositivo) {
        var colaborador = colaboradorRepository.buscarColaboradorEmPosseDoDispositivo(idDispositivo)
                .orElseThrow(() -> new RegistroInexistente("Não há Dispositivo em nossos registros com o dado informado"));

        return assemble.convertToDispositivoResponse(colaborador);
    }

    public List<DisposisitvoResponse> listarTodosOsDispositivosEmUso() {
        var colaboradores = colaboradorRepository.listarTodosOsDispositivosJaEmPosse();

        return colaboradores.stream()
                .map(colaborador -> assemble.convertToDispositivoResponse(colaborador))
                .toList();
    }

    public List<ResumoDispostivo> listarDispositivosDisponiveis() {
        return repository.listarDispositivosDisponiveis()
                .stream()
                .map(dispostivo -> assemble.convertToResumoDispositivo(dispostivo))
                .toList();
    }

    @Transactional
    public void delete(Long idDispositivo) {
        var colaborador =  colaboradorRepository.buscarColaboradorEmPosseDoDispositivo(idDispositivo);
        if(colaborador.isPresent()) {
            colaborador.get().setDispositivo(null);
        }
        repository.deleteById(idDispositivo);
        repository.flush();
    }

    @Transactional
    public void delete(String imei) {
        var colaborador =  colaboradorRepository.buscarColaboradorEmPosseDoDispositivo(imei);
        if(colaborador.isPresent()) {
            colaborador.get().setDispositivo(null);
        }
        repository.deleteByImei(imei);
        repository.flush();
    }
}
