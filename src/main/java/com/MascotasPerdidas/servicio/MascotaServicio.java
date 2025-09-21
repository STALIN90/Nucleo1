package com.MascotasPerdidas.servicio;


import com.MascotasPerdidas.entidad.Mascota;
import com.MascotasPerdidas.repositorio.MascotaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MascotaServicio {

    @Autowired
    private MascotaRepositorio mascotaRepositorio;

    public List<Mascota> obtenerTodasLasMascotas() {
        return mascotaRepositorio.findAll();
    }

    public Optional<Mascota> buscarMascotaPorId(Long id) {
        return mascotaRepositorio.findById(id);
    }

    public Mascota guardarMascota(Mascota mascota) {
        return mascotaRepositorio.save(mascota);
    }

    public void eliminarMascota(Long id) {
        mascotaRepositorio.deleteById(id);
    }

    public List<Mascota> buscarMascotasPorNombre(String nombre) {
        if (nombre == null || nombre.isEmpty()) {
            return mascotaRepositorio.findAll();
        }
        return mascotaRepositorio.findByNombreContainingIgnoreCase(nombre);
    }

    public List<Mascota> buscarMascotasPorEstado(String estado) {
        return mascotaRepositorio.findByEstado(estado);
    }

    public List<Mascota> buscarMascotasPorUsuario(Long idUsuario) {
        return mascotaRepositorio.findByUsuarioIdUsuario(idUsuario);
    }
}