package com.MascotasPerdidas.repositorio;


import com.MascotasPerdidas.entidad.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MascotaRepositorio extends JpaRepository<Mascota, Long> {

    List<Mascota> findByNombreContainingIgnoreCase(String nombre);

    List<Mascota> findByEstado(String estado);

    List<Mascota> findByUsuarioIdUsuario(Long idUsuario);
}