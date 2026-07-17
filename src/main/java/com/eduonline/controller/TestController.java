package com.eduonline.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.eduonline.entity.Usuario;
import com.eduonline.service.UsuarioService;

@Controller
public class TestController {


    @Autowired
    private UsuarioService usuarioService;


    @GetMapping("/test")
    public String prueba(){


        Optional<Usuario> usuario=usuarioService
                .buscarPorCodigo("ADM0001");


        if(usuario.isPresent()) {

            System.out.println("==============");

            System.out.println(usuario.get().getNombres());

            System.out.println(usuario.get().getApellidos());

            System.out.println(usuario.get().getRole().getNombreRol());

            System.out.println("==============");

        }


        return "login/login";

    }


}