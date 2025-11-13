package com.dssid.dev.tracker_device_api.core.repositories;

import com.dssid.dev.tracker_device_api.domain.entities.Dispositivo;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DispositivoRepository extends JpaRepository<Dispositivo, Long> {

    Optional<Dispositivo> findByImei(@NotBlank String imei);

    //TODO: REFATORAR CÓDIGO PARA VERIFICAR SE ELE TEM VINCULO COM O COLABORADOR
    @Query(value = "select dispositivo from Dispositivo dispositivo")
    List<Dispositivo> listarDispositivosDisponiveis();

    @Query("delete from Dispositivo d where d.imei = :imei")
    void deleteByImei(String imei);
}
