package com.dssid.dev.tracker_device_api.api.assemblies;


import com.dssid.dev.tracker_device_api.api.records.requests.DispositivoRequest;
import com.dssid.dev.tracker_device_api.api.records.responses.DisposisitvoResponse;
import com.dssid.dev.tracker_device_api.api.records.responses.ResumoDispostivo;
import com.dssid.dev.tracker_device_api.domain.entities.Colaborador;
import com.dssid.dev.tracker_device_api.domain.entities.Dispositivo;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DispositivoAssemble {

    private ModelMapper mapper;

    public Dispositivo convertToEntity(DispositivoRequest dispositivo) {
        return mapper.map(dispositivo, Dispositivo.class);
    }

    public DisposisitvoResponse convertToDispositivoResponse(Colaborador colaborardor) {
        return mapper.map(colaborardor, DisposisitvoResponse.class);
    }

    public ResumoDispostivo convertToResumoDispositivo(Dispositivo dispositivo) {
        return mapper.map(dispositivo, ResumoDispostivo.class);
    }

}
