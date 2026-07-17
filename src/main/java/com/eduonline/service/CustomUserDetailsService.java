package com.eduonline.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.eduonline.entity.Usuario;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UsuarioService usuarioService;

    @Override
    public UserDetails loadUserByUsername(String codigo) throws UsernameNotFoundException {

        Usuario usuario = usuarioService.buscarPorCodigo(codigo)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));


                    System.out.println("Usuario encontrado: " + usuario.getCodigo());
    System.out.println("Password BD: " + usuario.getPassword());
    System.out.println("Rol: " + usuario.getRole().getNombreRol());

        return User.builder()
                .username(usuario.getCodigo())
                .password(usuario.getPassword())
                .authorities(usuario.getRole().getNombreRol())
                .build();
    }
}