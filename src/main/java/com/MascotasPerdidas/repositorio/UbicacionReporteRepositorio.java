package com.MascotasPerdidas.repositorio;


import com.MascotasPerdidas.entidad.UbicacionReporte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UbicacionReporteRepositorio extends JpaRepository<UbicacionReporte, Long> {
    List<UbicacionReporte> findByMascotaIdMascota(Long idMascota);
    List<UbicacionReporte> findByUsuarioIdUsuario(Long idUsuario);
}
