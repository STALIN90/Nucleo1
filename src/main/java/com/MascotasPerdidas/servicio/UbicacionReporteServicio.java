package com.MascotasPerdidas.servicio;


import com.MascotasPerdidas.entidad.UbicacionReporte;
import com.MascotasPerdidas.repositorio.UbicacionReporteRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UbicacionReporteServicio {

    @Autowired
    private UbicacionReporteRepositorio ubicacionReporteRepositorio;

    public List<UbicacionReporte> obtenerTodosLosReportes() {
        return ubicacionReporteRepositorio.findAll();
    }

    public Optional<UbicacionReporte> buscarReportePorId(Long id) {
        return ubicacionReporteRepositorio.findById(id);
    }

    public UbicacionReporte guardarReporte(UbicacionReporte reporte) {
        return ubicacionReporteRepositorio.save(reporte);
    }

    public void eliminarReporte(Long id) {
        ubicacionReporteRepositorio.deleteById(id);
    }

    public List<UbicacionReporte> buscarReportesPorMascota(Long idMascota) {
        return ubicacionReporteRepositorio.findByMascotaIdMascota(idMascota);
    }

    public List<UbicacionReporte> buscarReportesPorUsuario(Long idUsuario) {
        return ubicacionReporteRepositorio.findByUsuarioIdUsuario(idUsuario);
    }
}