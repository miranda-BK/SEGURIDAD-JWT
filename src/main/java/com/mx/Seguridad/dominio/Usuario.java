package com.mx.Seguridad.dominio;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "USUARIO_JWT")
@Data
public class Usuario {
	
	@Id
	private String username;
	private String password;
	private String rol; //ADMIN o USER

}
