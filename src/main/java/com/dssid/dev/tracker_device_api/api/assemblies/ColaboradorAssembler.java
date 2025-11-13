package com.dssid.dev.tracker_device_api.api.assemblies;

import com.dssid.dev.tracker_device_api.api.records.responses.ResumoColaborador;
import com.dssid.dev.tracker_device_api.api.records.requests.ColaboradorRequest;
import com.dssid.dev.tracker_device_api.api.records.responses.ColaboradorResponse;
import com.dssid.dev.tracker_device_api.domain.entities.Colaborador;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class ColaboradorAssembler {

    private ModelMapper mapper;

    public Colaborador convertToEntity(ColaboradorRequest colaborador) {
        return mapper.map(colaborador, Colaborador.class);
    }

    public ColaboradorResponse convertToResponse(Colaborador colaborador) {
        return mapper.map(colaborador, ColaboradorResponse.class);
    }

    public ResumoColaborador convertToResumoColaborador(Colaborador colaborador) {
        return mapper.map(colaborador, ResumoColaborador.class);
    }
}
