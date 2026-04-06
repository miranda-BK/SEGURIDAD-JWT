package com.mx.Seguridad.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	//@Autowired
	//private JWTFilter jwtFilter;
    private final JWTFilter jwtFilter; 
    // Filtro JWT que se ejecutará antes del filtro de autenticación por usuario/contraseña

    public SecurityConfig(JWTFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
        // Inyección de dependencias por constructor (forma recomendada)
    }
	
	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
		return http
				.csrf(csrf -> csrf.disable())
				.authorizeHttpRequests(auth -> auth
						.requestMatchers("/usuario/**").permitAll()
						.requestMatchers("/detalle/**").permitAll()
						.requestMatchers("/config/**").hasRole("ADMIN")
						.requestMatchers("/cliente").hasRole("USER")
						.requestMatchers("/info/**").hasAnyRole("ADMIN", "USER")
						.anyRequest().authenticated()
						)
				.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
				.build();
	}
	
	@Bean
	PasswordEncoder passwordEncoder() { 
		return new BCryptPasswordEncoder();
	}

}
