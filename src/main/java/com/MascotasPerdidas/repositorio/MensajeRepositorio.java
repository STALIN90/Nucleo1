package com.MascotasPerdidas.repositorio;


import com.MascotasPerdidas.entidad.Mensaje;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MensajeRepositorio extends JpaRepository<Mensaje, Long> {
    List<Mensaje> findByEmisorIdUsuarioOrReceptorIdUsuario(Long emisorId, Long receptorId);
    List<Mensaje> findByMascotaIdMascota(Long idMascota);
}