package com.dssid.dev.tracker_device_api.core.services;


import com.dssid.dev.tracker_device_api.api.assemblies.ColaboradorAssembler;
import com.dssid.dev.tracker_device_api.exceptions.RegistroInexistente;
import com.dssid.dev.tracker_device_api.api.records.responses.ResumoColaborador;
import com.dssid.dev.tracker_device_api.api.records.requests.ColaboradorRequest;
import com.dssid.dev.tracker_device_api.api.records.responses.ColaboradorResponse;
import com.dssid.dev.tracker_device_api.core.repositories.ColaboradorRepository;
import com.dssid.dev.tracker_device_api.domain.entities.Colaborador;
import com.dssid.dev.tracker_device_api.domain.entities.Dispositivo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ColaboradorService {

    private ColaboradorRepository repository;

    private ColaboradorAssembler assembler;

    public ColaboradorResponse salvar(ColaboradorRequest colaborador) {
        var entity = assembler.convertToEntity(colaborador);

        return assembler.convertToResponse(entity);
    }

    @Transactional
    public ColaboradorResponse atualizarComId(Long id, ColaboradorRequest request) {
        var entity = encontrarPorIdOrLancarException(id);
        entity.setCpf(request.cpf());
        entity.setCargo(request.cargo());
        entity.setMatricula(request.matricula());
        entity.setNome(request.nome());
        return assembler.convertToResponse(entity);
    }

    private Colaborador encontrarPorIdOrLancarException(Long id) {
        return repository.findById(id).orElseThrow(() -> new RegistroInexistente("Colaborador inexistente com o identificador: "+ id));
    }

    @Transactional
    public ColaboradorResponse atualizarComCpf(String cpf, ColaboradorRequest request) {
        var entity = encontrarPorCpfOuLancarException(cpf);
        entity.setCpf(request.cpf());
        entity.setCargo(request.cargo());
        entity.setMatricula(request.matricula());
        entity.setNome(request.nome());
        return assembler.convertToResponse(entity);
    }

    @Transactional
    public ColaboradorResponse atualizar(String cpf, Dispositivo dispositivo) {
        var entity = encontrarPorCpfOuLancarException(cpf);

        entity.setDispositivo(dispositivo);
        return assembler.convertToResponse(entity);
    }

    public Colaborador encontrarPorCpfOuLancarException(String cpf){
        return  repository.findByCpf(cpf)
                .orElseThrow(() -> new RegistroInexistente("Não há registro de colaborador com o CPF: " + cpf));
    }

    public Colaborador buscarPorId(Long id){
        return  repository.findById(id)
                .orElseThrow(() -> new RegistroInexistente("Não há registro de colaborador com o identificador: " + id));
    }

    @Transactional
    public boolean reativarColaborador(String cpf) {
        var entity = encontrarPorCpfOuLancarException(cpf);
        entity.setAtivo(true);
        return true;
    }

    @Transactional
    public boolean desativarColaborador(String cpf) {
        var entity = encontrarPorCpfOuLancarException(cpf);
        entity.setAtivo(false);
        return true;
    }

    public List<ResumoColaborador> listarTodosColaboradores() {
        return repository.findAll()
                .stream()
                .map(colaborador -> assembler.convertToResumoColaborador(colaborador))
                .toList();
    }

    public List<ResumoColaborador> buscarColaboradoresPorFiltro(String filtro) {
        return repository.buscarColaboradoresPorFiltro(filtro)
                .stream()
                .map(colaborador -> assembler.convertToResumoColaborador(colaborador))
                .toList();
    }
}
