package com.MascotasPerdidas.controlador;

import com.MascotasPerdidas.entidad.Mascota;
import com.MascotasPerdidas.entidad.Usuario;
import com.MascotasPerdidas.servicio.MascotaServicio;
import com.MascotasPerdidas.servicio.UsuarioServicio;
import com.MascotasPerdidas.servicio.PdfService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Controller
public class MascotaControlador {

    @Autowired
    private MascotaServicio mascotaServicio;
    @Autowired
    private UsuarioServicio usuarioServicio;
    @Autowired
    private PdfService pdfService;
    @GetMapping("/")
    public String bienvenida(Model model) {
        model.addAttribute("mensaje", "Bienvenido a la Plataforma de Búsqueda y Rescate de Mascotas.");
        return "bienvenida";
    }
    @GetMapping("/mascotas")
    public String mostrarMascotas(@RequestParam(name="buscarNombre", required = false, defaultValue = "") String buscarNombre, Model model){
        List<Mascota> mascotas = mascotaServicio.buscarMascotasPorNombre(buscarNombre);
        model.addAttribute("buscarNombre", buscarNombre);
        model.addAttribute("mascotas", mascotas);
        return "listaMascotas";
    }

    @GetMapping("/formularioMascota")
    public String formularioMascota(Model model){
        model.addAttribute("mascota", new Mascota());
        List<Usuario> usuarios = usuarioServicio.obtenerTodosLosUsuarios();
        model.addAttribute("usuarios", usuarios);
        return "formularioMascota";
    }

    @PostMapping("/guardarMascota")
    public String crearMascota(Mascota mascota){
        if (mascota.getFechaReporte() == null) {
            mascota.setFechaReporte(LocalDate.now());
        }
        mascotaServicio.guardarMascota(mascota);
        return "redirect:/mascotas";
    }

    @GetMapping("/editarMascota/{id}")
    public String actualizarMascota(@PathVariable Long id, Model model){
        Optional<Mascota> mascota = mascotaServicio.buscarMascotaPorId(id);
        model.addAttribute("mascota", mascota.orElse(new Mascota()));
        List<Usuario> usuarios = usuarioServicio.obtenerTodosLosUsuarios();
        model.addAttribute("usuarios", usuarios);
        return "formularioMascota";
    }

    @GetMapping("/eliminarMascota/{id}")
    public String eliminarMascota(@PathVariable Long id){
        mascotaServicio.eliminarMascota(id);
        return "redirect:/mascotas";
    }

    // Endpoint para generar el PDF de mascotas
    @GetMapping("/mascotas/pdf")
    public ResponseEntity<byte[]> generarPdfMascotas() {
        List<Mascota> mascotas = mascotaServicio.obtenerTodasLasMascotas();
        byte[] pdfBytes = pdfService.generarPdfMascotas(mascotas);

        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Disposition", "inline; filename=mascotas.pdf");

        return ResponseEntity.ok()
                .headers(headers)
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdfBytes);
    }
}