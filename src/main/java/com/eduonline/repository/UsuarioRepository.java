package com.eduonline.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.eduonline.entity.Usuario;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, String> {

    Optional<Usuario> findByCodigo(String codigo);

    List<Usuario> findAllByOrderByCodigoAsc();

    List<Usuario> findByRole_NombreRolOrderByNombresAsc(String nombreRol);

    List<Usuario> findByRole_NombreRolOrderByApellidosAsc(String nombreRol);

    long countByRole_NombreRol(String nombreRol);    
}