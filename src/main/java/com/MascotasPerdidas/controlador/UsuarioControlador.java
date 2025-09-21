package com.MascotasPerdidas.controlador;

import com.MascotasPerdidas.entidad.Usuario;
import com.MascotasPerdidas.servicio.UsuarioServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;

@Controller
public class UsuarioControlador {

    @Autowired
    private UsuarioServicio usuarioServicio;

    @GetMapping("/usuarios")
    public String mostrarUsuarios(@RequestParam(name="buscarNombre", required = false, defaultValue = "") String buscarNombre, Model model){
        List<Usuario> usuarios = usuarioServicio.obtenerTodosLosUsuarios();
        model.addAttribute("usuarios", usuarios);
        model.addAttribute("buscarNombre", buscarNombre);
        return "listaUsuarios";
    }

    @GetMapping("/formularioUsuario")
    public String formularioUsuario(Model model){
        model.addAttribute("usuario", new Usuario());
        return "formularioUsuario";
    }

    @PostMapping("/guardarUsuario")
    public String crearUsuario(Usuario usuario){
        usuarioServicio.guardarUsuario(usuario);
        return "redirect:/usuarios";
    }

    @GetMapping("/editarUsuario/{id}")
    public String actualizarUsuario(@PathVariable Long id, Model model){
        Optional<Usuario> usuario = usuarioServicio.buscarUsuarioPorId(id);
        model.addAttribute("usuario", usuario.orElse(new Usuario()));
        return "formularioUsuario";
    }

    @GetMapping("/eliminarUsuario/{id}")
    public String eliminarUsuario(@PathVariable Long id){
        usuarioServicio.eliminarUsuario(id);
        return "redirect:/usuarios";
    }
}
