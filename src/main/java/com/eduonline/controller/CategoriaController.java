package com.eduonline.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.eduonline.entity.Categoria;
import com.eduonline.service.CategoriaService;

@Controller
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @GetMapping("/admin/categorias")
    public String listarCategorias(Model model) {

        model.addAttribute(
                "categorias",
                categoriaService.listarCategorias()
        );

        model.addAttribute("paginaActiva", "categorias");

        return "admin/categorias/lista";
    }

@GetMapping("/admin/categorias/nueva")
public String nuevaCategoria(Model model) {

    model.addAttribute("categoria", new Categoria());
    model.addAttribute("modoEdicion", false);

    return "admin/categorias/formulario";
}

    @PostMapping("/admin/categorias/guardar")
    public String guardarCategoria(Categoria categoria) {

        categoriaService.guardarCategoria(categoria);

        return "redirect:/admin/categorias?guardado";
    }

    @GetMapping("/admin/categorias/editar/{id}")
public String editarCategoria(
        @PathVariable("id") Integer idCategoria,
        Model model) {

    Categoria categoria =
            categoriaService.buscarPorId(idCategoria);

    model.addAttribute("categoria", categoria);
    model.addAttribute("modoEdicion", true);


    return "admin/categorias/formulario";
}

}