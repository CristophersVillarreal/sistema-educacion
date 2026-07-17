package com.eduonline.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.eduonline.entity.Role;
import com.eduonline.entity.Usuario;
import com.eduonline.repository.RoleRepository;
import com.eduonline.service.UsuarioService;

@Controller
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private RoleRepository roleRepository;

    @GetMapping("/admin/usuarios")
    public String listarUsuarios(Model model) {

        model.addAttribute("usuarios", usuarioService.listarUsuarios());
        model.addAttribute("paginaActiva", "usuarios");

        return "admin/usuarios/lista";
    }

    @GetMapping("/admin/usuarios/nuevo")
    public String nuevoUsuario(Model model) {

        Usuario usuario = new Usuario();
        usuario.setActivo(true);

        model.addAttribute("usuario", usuario);
        model.addAttribute("roles", roleRepository.findAll());
        model.addAttribute("modoEdicion", false);

        return "admin/usuarios/formulario";
    }

    @PostMapping("/admin/usuarios/guardar")
    public String guardarUsuario(
            Usuario usuario,
            @RequestParam("idRol") Integer idRol) {

        Role role = roleRepository.findById(idRol)
                .orElseThrow(() -> new IllegalArgumentException(
                        "El rol seleccionado no existe"));

        usuario.setRole(role);

        if (usuario.getActivo() == null) {
            usuario.setActivo(false);
        }

        usuarioService.guardarUsuario(usuario);

        return "redirect:/admin/usuarios?guardado";
    }

    @GetMapping("/admin/usuarios/editar/{codigo}")
    public String editarUsuario(@PathVariable String codigo, Model model) {

        Usuario usuario = usuarioService.buscarPorCodigo(codigo)
            .orElseThrow(() -> new IllegalArgumentException(
                    "Usuario no encontrado: " + codigo));

        model.addAttribute("usuario", usuario);
        model.addAttribute("roles", roleRepository.findAll());
        model.addAttribute("modoEdicion", true);
    return "admin/usuarios/formulario";
}

@GetMapping("/admin/usuarios/ver/{codigo}")
public String verUsuario(
        @PathVariable String codigo,
        Model model) {

    model.addAttribute(
            "usuario",
            usuarioService.obtenerUsuario(codigo)
    );


    return "admin/usuarios/detalle";
}

@PostMapping("/admin/usuarios/estado/{codigo}")
public String cambiarEstado(
        @PathVariable String codigo) {

    usuarioService.cambiarEstado(codigo);

    return "redirect:/admin/usuarios?estado";
}

}