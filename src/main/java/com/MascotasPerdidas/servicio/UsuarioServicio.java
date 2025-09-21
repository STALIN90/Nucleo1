package com.MascotasPerdidas.servicio;


import com.MascotasPerdidas.entidad.Usuario;
import com.MascotasPerdidas.repositorio.UsuarioRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioServicio {

    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    public List<Usuario> obtenerTodosLosUsuarios() {
        return usuarioRepositorio.findAll();
    }

    public Optional<Usuario> buscarUsuarioPorId(Long id) { // Nombre del método visto en tu código original
        return usuarioRepositorio.findById(id);
    }

    public Usuario guardarUsuario(Usuario usuario) {
        // En esta versión original, la contraseña NO se encripta aquí.
        // Asume que la encriptación se maneja en otro lugar o no se aplica aún.
        return usuarioRepositorio.save(usuario);
    }

    public void eliminarUsuario(Long id) {
        usuarioRepositorio.deleteById(id);
    }

    public List<Usuario> buscarVoluntarios() {
        // Asume que el rol se guarda como "voluntario"
        return usuarioRepositorio.findByRol("voluntario");
    }

    public Optional<Usuario> buscarUsuarioPorCorreo(String correo) {
        return usuarioRepositorio.findByCorreo(correo);
    }
}