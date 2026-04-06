package com.mx.Seguridad.service;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.mx.Seguridad.dao.IUsuarioDao;
import com.mx.Seguridad.dominio.Usuario;

@Service
public class UserDetailsServiceImpl  implements UserDetailsService{
	
	private final IUsuarioDao dao;
	
	public UserDetailsServiceImpl(IUsuarioDao dao) {
		this.dao = dao;
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Usuario usuario = dao.findByUsername(username)
				.orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));
		return User.builder()
				.username(usuario.getUsername())
				.password(usuario.getPassword())
				.roles(usuario.getRol())
				.build();
	}

}
