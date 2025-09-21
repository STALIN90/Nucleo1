package com.MascotasPerdidas.controlador;

import com.MascotasPerdidas.entidad.Mensaje;
import com.MascotasPerdidas.entidad.Mascota;
import com.MascotasPerdidas.entidad.Usuario;
import com.MascotasPerdidas.servicio.MensajeServicio;
import com.MascotasPerdidas.servicio.MascotaServicio;
import com.MascotasPerdidas.servicio.UsuarioServicio;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;

@Controller
public class MensajeControlador {

    @Autowired
    private MensajeServicio mensajeServicio;

    @Autowired
    private UsuarioServicio usuarioServicio;

    @Autowired
    private MascotaServicio mascotaServicio;

    @GetMapping("/mensajes")
    public String mostrarMensajes(Model model){
        List<Mensaje> mensajes = mensajeServicio.obtenerTodosLosMensajes();
        model.addAttribute("mensajes", mensajes);
        return "listaMensajes";
    }

    @GetMapping("/formularioMensaje")
    public String formularioMensaje(Model model){
        model.addAttribute("mensaje", new Mensaje());
        List<Usuario> usuarios = usuarioServicio.obtenerTodosLosUsuarios();
        model.addAttribute("usuarios", usuarios);
        List<Mascota> mascotas = mascotaServicio.obtenerTodasLasMascotas();
        model.addAttribute("mascotas", mascotas);
        return "formularioMensaje";
    }

    @PostMapping("/guardarMensaje")
    public String crearMensaje(@Valid Mensaje mensaje, BindingResult result, Model model){
        if (result.hasErrors()) {
            List<Usuario> usuarios = usuarioServicio.obtenerTodosLosUsuarios();
            model.addAttribute("usuarios", usuarios);
            List<Mascota> mascotas = mascotaServicio.obtenerTodasLasMascotas();
            model.addAttribute("mascotas", mascotas);
            return "formularioMensaje";
        }
        mensajeServicio.guardarMensaje(mensaje);
        return "redirect:/mensajes";
    }

    @GetMapping("/editarMensaje/{id}")
    public String actualizarMensaje(@PathVariable Long id, Model model){
        Optional<Mensaje> mensaje = mensajeServicio.buscarMensajePorId(id);
        model.addAttribute("mensaje", mensaje.orElse(new Mensaje()));
        List<Usuario> usuarios = usuarioServicio.obtenerTodosLosUsuarios();
        model.addAttribute("usuarios", usuarios);
        List<Mascota> mascotas = mascotaServicio.obtenerTodasLasMascotas();
        model.addAttribute("mascotas", mascotas);
        return "formularioMensaje";
    }

    @GetMapping("/eliminarMensaje/{id}")
    public String eliminarMensaje(@PathVariable Long id){
        mensajeServicio.eliminarMensaje(id);
        return "redirect:/mensajes";
    }


    @GetMapping("/mensajes/conversacion")
    public String verConversacion(@RequestParam Long emisorId, @RequestParam Long receptorId, Model model) {
        List<Mensaje> mensajes = mensajeServicio.buscarMensajesDeConversacion(emisorId, receptorId);
        model.addAttribute("mensajes", mensajes);

        return "conversacionMensajes";
    }
}