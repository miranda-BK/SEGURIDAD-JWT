package com.mx.Seguridad.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.Seguridad.dao.IUsuarioDao;
import com.mx.Seguridad.dominio.Usuario;
import com.mx.Seguridad.security.JWTUtil;
import com.mx.Seguridad.service.UsuarioService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("usuario")
@RequiredArgsConstructor
public class UsuarioWS {
	
	@Autowired
	private IUsuarioDao dao;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	private final UsuarioService service;
	
	private final JWTUtil jwtUtil;
	
	@PostMapping("/registro")
	public Usuario registro(@RequestBody Usuario usuario) {
		return service.registrar(usuario);
	}
	
	@PostMapping("/login")
	public String login(@RequestBody Usuario usuarioRequest) {
		Usuario usuario = dao.findByUsername(usuarioRequest.getUsername())
				.orElseThrow(() -> new RuntimeException("Username not found"));
		
		if(!passwordEncoder.matches(usuarioRequest.getPassword(), usuario.getPassword())) {
			throw new RuntimeException("Contraseña incorrecta");
		}
		
		return jwtUtil.generateToken(usuario.getUsername(), usuario.getRol());
	}

}
