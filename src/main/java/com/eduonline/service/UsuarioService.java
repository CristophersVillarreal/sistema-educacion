package com.eduonline.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.eduonline.entity.Usuario;
import com.eduonline.repository.UsuarioRepository;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public Optional<Usuario> buscarPorCodigo(String codigo) {
        return usuarioRepository.findByCodigo(codigo);
    }

    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAllByOrderByCodigoAsc();
    }

    public Usuario guardarUsuario(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    public Usuario obtenerUsuario(String codigo) {

    return usuarioRepository.findById(codigo)
            .orElseThrow(() ->
                    new IllegalArgumentException(
                            "Usuario no encontrado: " + codigo
                    ));
}

public void cambiarEstado(String codigo) {

    Usuario usuario = obtenerUsuario(codigo);

    boolean estadoActual =
            Boolean.TRUE.equals(usuario.getActivo());

    usuario.setActivo(!estadoActual);

    usuarioRepository.save(usuario);
}

public List<Usuario> listarPorRol(String nombreRol) {

    return usuarioRepository
            .findByRole_NombreRolOrderByApellidosAsc(nombreRol);
}

public Usuario obtenerPorCodigo(String codigo) {

    return usuarioRepository.findById(codigo)
            .orElseThrow(() ->
                    new IllegalArgumentException(
                            "Usuario no encontrado: " + codigo
                    ));
}

public Usuario actualizarPerfil(
        String codigo,
        String telefono,
        String fotoPerfilUrl) {

    Usuario usuario = obtenerPorCodigo(codigo);

    usuario.setTelefono(telefono);
    usuario.setFotoPerfilUrl(fotoPerfilUrl);

    return usuarioRepository.save(usuario);
}

public Usuario cambiarPassword(
        String codigo,
        String passwordActual,
        String passwordNueva) {

    Usuario usuario = obtenerPorCodigo(codigo);

    if (!usuario.getPassword().equals(passwordActual)) {

        throw new IllegalArgumentException(
                "La contraseña actual es incorrecta"
        );
    }

    usuario.setPassword(passwordNueva);

    return usuarioRepository.save(usuario);
}

}