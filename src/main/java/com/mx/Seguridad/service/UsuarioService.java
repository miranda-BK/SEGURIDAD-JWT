package com.mx.Seguridad.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.mx.Seguridad.dao.IUsuarioDao;
import com.mx.Seguridad.dominio.Usuario;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsuarioService {
	
	private final IUsuarioDao dao;
	private final PasswordEncoder enconder;
	
	public Usuario registrar(Usuario usuario) {
		usuario.setPassword(enconder.encode(usuario.getPassword()));
		return dao.save(usuario);
	}
}
