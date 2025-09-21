package com.MascotasPerdidas.repositorio;



import com.MascotasPerdidas.entidad.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepositorio extends JpaRepository<Usuario, Long> {
    List<Usuario> findByRol(String rol);
    Optional<Usuario> findByCorreo(String correo);
}