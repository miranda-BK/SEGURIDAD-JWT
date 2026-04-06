package com.mx.Seguridad.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("config")
public class Configuracion {
	
	@GetMapping
	public String config() {
		return "Solo ADMIN";
	}

}
