package com.MascotasPerdidas.controlador;

import com.MascotasPerdidas.entidad.UbicacionReporte;
import com.MascotasPerdidas.entidad.Mascota;
import com.MascotasPerdidas.entidad.Usuario;
import com.MascotasPerdidas.servicio.UbicacionReporteServicio;
import com.MascotasPerdidas.servicio.MascotaServicio;
import com.MascotasPerdidas.servicio.UsuarioServicio;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;

@Controller
public class UbicacionReporteControlador {

    @Autowired
    private UbicacionReporteServicio ubicacionReporteServicio;

    @Autowired
    private MascotaServicio mascotaServicio;

    @Autowired
    private UsuarioServicio usuarioServicio;

    @GetMapping("/ubicaciones")
    public String mostrarUbicaciones(Model model){
        List<UbicacionReporte> reportes = ubicacionReporteServicio.obtenerTodosLosReportes();
        model.addAttribute("reportes", reportes);
        return "listaUbicaciones";
    }

    @GetMapping("/formularioUbicacion")
    public String formularioUbicacion(Model model){
        model.addAttribute("ubicacionReporte", new UbicacionReporte());
        List<Mascota> mascotas = mascotaServicio.obtenerTodasLasMascotas();
        model.addAttribute("mascotas", mascotas);
        List<Usuario> usuarios = usuarioServicio.obtenerTodosLosUsuarios();
        model.addAttribute("usuarios", usuarios);
        return "formularioUbicacion";
    }

    @PostMapping("/guardarUbicacion")
    public String crearUbicacion(@Valid UbicacionReporte ubicacionReporte, BindingResult result, Model model){
        if (result.hasErrors()) {
            List<Mascota> mascotas = mascotaServicio.obtenerTodasLasMascotas();
            model.addAttribute("mascotas", mascotas);
            List<Usuario> usuarios = usuarioServicio.obtenerTodosLosUsuarios();
            model.addAttribute("usuarios", usuarios);
            return "formularioUbicacion";
        }
        ubicacionReporteServicio.guardarReporte(ubicacionReporte);
        return "redirect:/ubicaciones";
    }

    @GetMapping("/editarUbicacion/{id}")
    public String actualizarUbicacion(@PathVariable Long id, Model model){
        Optional<UbicacionReporte> reporte = ubicacionReporteServicio.buscarReportePorId(id);
        model.addAttribute("ubicacionReporte", reporte.orElse(new UbicacionReporte()));
        List<Mascota> mascotas = mascotaServicio.obtenerTodasLasMascotas();
        model.addAttribute("mascotas", mascotas);
        List<Usuario> usuarios = usuarioServicio.obtenerTodosLosUsuarios();
        model.addAttribute("usuarios", usuarios);
        return "formularioUbicacion";
    }

    @GetMapping("/eliminarUbicacion/{id}")
    public String eliminarUbicacion(@PathVariable Long id){
        ubicacionReporteServicio.eliminarReporte(id);
        return "redirect:/ubicaciones";
    }

    @GetMapping("/ubicaciones/mascota/{mascotaId}")
    public String verUbicacionesPorMascota(@PathVariable Long mascotaId, Model model) {
        List<UbicacionReporte> reportes = ubicacionReporteServicio.buscarReportesPorMascota(mascotaId);
        Optional<Mascota> mascota = mascotaServicio.buscarMascotaPorId(mascotaId);
        model.addAttribute("reportes", reportes);
        model.addAttribute("mascota", mascota.orElse(null));
        return "listaUbicacionesPorMascota";
    }
}