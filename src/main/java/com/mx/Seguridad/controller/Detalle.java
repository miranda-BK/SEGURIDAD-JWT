package com.mx.Seguridad.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("detalle")
public class Detalle {
	
	@GetMapping
	public String detalle() {
		return "Endpoint publico"; 
	}


}
