package com.mx.Seguridad.security;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
//import lombok.RequiredArgsConstructor;
import jakarta.annotation.PostConstruct;

@Component
//@RequiredArgsConstructor
public class JWTUtil {
	
	//Inyectamos los valores desde el application.properties
	@Value("${jwt.secret}")
	private String secret;
	
	@Value("${jwt.expiration}")
	private Long expiration;
	
	/*@Value("${jwt.secret:defaultSecretKeyThatIsLongEnoughForHS512}")
	private String secret;

	@Value("${jwt.expiration:300000}")
	private Long expiration;*/

	
	// --------- Agrega este método ----------
    @PostConstruct
    public void init() {
        System.out.println(">>> SECRET: " + secret);
        System.out.println(">>> EXPIRATION: " + expiration);
    }
    // ---------------------------------------
	
	//Metodo para generar un token JWT
	public String generateToken(String username, String rol) {
		//Generamos la clave criptografica valida para H2512
		SecretKey key = Keys.hmacShaKeyFor(secret.getBytes());
		//Construimos y devolvemos el token
		return Jwts.builder()
				.claim("rol", rol) //Agregamos el rol al usuario
				.setSubject(username) //Identificador principal
				.setIssuedAt(new Date()) //Fecha de creacion
				//Fecha de expiracion (fecha actual + tiempo de expiracion)
				.setExpiration(new Date(System.currentTimeMillis() + expiration))
				//Firma del token usando el algoritmo HS512
				.signWith(key, io.jsonwebtoken.SignatureAlgorithm.HS512)
				//Compactamos y devolvemos
				.compact(); 
	}
	
	//Metodo para validar el token, comprobando su integridad
	public boolean validateToken(String token) {
		try {
			//Generamos la misma clave para validar
			SecretKey key = Keys.hmacShaKeyFor(secret.getBytes());
			
			//Parseamos la firma que valida la estructura del token
			Jwts.parserBuilder()
			.setSigningKey(key)
			.build()
			.parseClaimsJws(token);
			
			return true;
		}catch (JwtException e) {
			return false;
		}
	}
	
	//Metodo que extrae el username del token
	public String extractUsername(String token) {
		SecretKey key = Keys.hmacShaKeyFor(secret.getBytes());
		
		//Construimos y devolvermos el username del token
		return Jwts.parserBuilder()
				.setSigningKey(key)
				.build()
				.parseClaimsJws(token) //Parseamos y validamos el token
				.getBody() //Obtenemos el cuerpo (claims)
				.getSubject(); //Recuperamos el username del token
	}
	
	public String extractRole(String token) {
		SecretKey key = Keys.hmacShaKeyFor(secret.getBytes());
		
		return Jwts.parserBuilder()
				.setSigningKey(key)
				.build()
				.parseClaimsJws(token)
				.getBody()
				.get("rol", String.class);
	} 

}
