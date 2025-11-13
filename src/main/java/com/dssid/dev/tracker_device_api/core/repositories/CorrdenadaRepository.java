package com.dssid.dev.tracker_device_api.core.repositories;


import com.dssid.dev.tracker_device_api.domain.entities.Coordenada;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface CorrdenadaRepository extends JpaRepository<Coordenada, UUID> {

    @Query("Select coordenada from Coordenada coordenada join fetch coordenada.dispositivo dispositivo where dispositivo.idDispositivo = :idDispositivo")
    List<Coordenada> findByDispositivoIdDispositivo(Long idDispositivo);

    @Query("Select coordenada from Coordenada coordenada join fetch coordenada.dispositivo dispositivo where dispositivo.idDispositivo = :idDispositivo order by coordenada.registradoEm desc limit 1" )
    List<Coordenada>  buscarUltimasCoordenadasDoColaborador(Long idDispositivo);
}
