package com.dssid.dev.tracker_device_api.core.repositories;


import com.dssid.dev.tracker_device_api.domain.entities.Colaborador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ColaboradorRepository extends JpaRepository<Colaborador, Long> {

    boolean existsByCpf(String cpf);

    Optional<Colaborador> findByCpf(String cpf);

    @Query("select colaborador from Colaborador colaborador where colaborador.nome = :filtro or colaborador.cpf = :filtro or colaborador.matricula = :filtro")
    List<Colaborador> buscarColaboradoresPorFiltro(String filtro);

    @Query("select colaborador from Colaborador colaborador where colaborador.nome = :filtro or colaborador.cpf = :filtro or colaborador.matricula = :filtro")
    Optional<Colaborador> buscarColaboradorPorFiltro(String filtro);

    @Query("select colaborador from Colaborador colaborador join fetch colaborador.dispositivo dispositivo where dispositivo.imei = :imei")
    Optional<Colaborador> buscarColaboradorEmPosseDoDispositivo(String imei);

    @Query("select colaborador from Colaborador colaborador join fetch colaborador.dispositivo dispositivo where dispositivo.idDispositivo = :idDispositivo")
    Optional<Colaborador> buscarColaboradorEmPosseDoDispositivo(Long idDispositivo);

    @Query("select colaborador from Colaborador colaborador join fetch colaborador.dispositivo  where colaborador.dispositivo is not null")
    List<Colaborador> listarTodosOsDispositivosJaEmPosse();
}
