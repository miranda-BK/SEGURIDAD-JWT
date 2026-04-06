package com.mx.Seguridad.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.Seguridad.dominio.Usuario;

public interface IUsuarioDao extends JpaRepository<Usuario, String>{
	
	Optional<Usuario> findByUsername(String username);

}
