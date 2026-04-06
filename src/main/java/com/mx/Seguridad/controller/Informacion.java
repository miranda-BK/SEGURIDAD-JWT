package com.mx.Seguridad.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("info")
public class Informacion {
	
	@GetMapping
	public String informacion() {
		return "ADMIN y USER";
	}

}
