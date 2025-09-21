package com.MascotasPerdidas.servicio;

import com.MascotasPerdidas.entidad.Mensaje;
import com.MascotasPerdidas.repositorio.MensajeRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MensajeServicio {

    @Autowired
    private MensajeRepositorio mensajeRepositorio;

    public List<Mensaje> obtenerTodosLosMensajes() {
        return mensajeRepositorio.findAll();
    }

    public Optional<Mensaje> buscarMensajePorId(Long id) {
        return mensajeRepositorio.findById(id);
    }

    public Mensaje guardarMensaje(Mensaje mensaje) {
        return mensajeRepositorio.save(mensaje);
    }

    public void eliminarMensaje(Long id) {
        mensajeRepositorio.deleteById(id);
    }

    public List<Mensaje> buscarMensajesDeConversacion(Long idUsuario1, Long idUsuario2) {

        return mensajeRepositorio.findByEmisorIdUsuarioOrReceptorIdUsuario(idUsuario1, idUsuario2);
    }

    public List<Mensaje> buscarMensajesPorMascota(Long idMascota) {
        return mensajeRepositorio.findByMascotaIdMascota(idMascota);
    }
}