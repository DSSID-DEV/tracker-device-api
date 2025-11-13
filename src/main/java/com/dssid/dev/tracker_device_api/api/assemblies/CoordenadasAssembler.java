package com.dssid.dev.tracker_device_api.api.assemblies;

import com.dssid.dev.tracker_device_api.api.records.requests.CoordenadaResquest;
import com.dssid.dev.tracker_device_api.api.records.responses.CoordenadaResponse;
import com.dssid.dev.tracker_device_api.api.records.responses.ResumoCoordenada;
import com.dssid.dev.tracker_device_api.domain.entities.Colaborador;
import com.dssid.dev.tracker_device_api.domain.entities.Coordenada;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CoordenadasAssembler {

    @Autowired
    private ModelMapper mapper;

    public Coordenada toEntity(CoordenadaResquest coordenada) {
        return mapper.map(coordenada, Coordenada.class);
    }

    public CoordenadaResponse toResponse(Coordenada coordenada) {

        return mapper.map(coordenada, CoordenadaResponse.class);
    }

    public ResumoCoordenada toResumoCoordendas(Colaborador colaborador, List<Coordenada> list) {
        var coordenadas = list.stream()
                .map(this::toResponse)
                .toList();
        return  ResumoCoordenada.builder()
                .nome(colaborador.getNome())
                .matricula(colaborador.getMatricula())
                .cargo(colaborador.getCargo())
                .numero(colaborador.getDispositivo().getNumero())
                .imei(colaborador.getDispositivo().getImei())
                .coordenadas(coordenadas).build();
    }
}
