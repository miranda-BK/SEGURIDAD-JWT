package com.mx.Seguridad.security;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import com.mx.Seguridad.controller.Configuracion;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JWTFilter extends OncePerRequestFilter {
	
	//Inyecciones
	private final JWTUtil jwtUtil;
	
	private final UserDetailsService userDetailsService;
	
	public JWTFilter(JWTUtil jwtUtil, UserDetailsService userDetailsService) {
		this.jwtUtil = jwtUtil;
		this.userDetailsService = userDetailsService;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		
		System.out.println(request);
		
		//Obtenemos el encabezado de autenticacion
		String authHeader = request.getHeader("Authorization");
		
		System.out.println(authHeader);
		
		//Verificamos que tenga el formato correcto (Bearer <token>)
		if(authHeader != null && authHeader.startsWith("Bearer ")) {
			//Extraemos el token
			String token = authHeader.substring(7);
			//Verificamos que sea un token valido
			
			System.out.println(token);
			
			if(jwtUtil.validateToken(token)) {
				System.out.println("dentro");
				//Extraemos el username del token
				String username = jwtUtil.extractUsername(token);
				//Cargamos el usuario de la bd 
				UserDetails userDetails = userDetailsService.loadUserByUsername(username);
				//Creamos un objeto de autenticacion con el username, credencial en null y el rol
				UsernamePasswordAuthenticationToken authentication = 
						new UsernamePasswordAuthenticationToken(
								userDetails, 
								null, 
								userDetails.getAuthorities());
				//Agregamos detalle extras de la peticion como el id, ip, sesion actual, etc
				authentication.setDetails(
						new WebAuthenticationDetailsSource().buildDetails(request));
				//Guardamos la autenticacion en el contexto de spring
				SecurityContextHolder.getContext().setAuthentication(authentication);
			}
		}
		//Pasamos la peticon al siguiente filtro de la cadena
		filterChain.doFilter(request, response);
	}
}
