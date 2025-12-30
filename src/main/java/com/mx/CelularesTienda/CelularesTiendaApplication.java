package com.mx.CelularesTienda;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;

@EntityScan(basePackages = "com.mx.CelularesTienda.Dominio")
@SpringBootApplication
public class CelularesTiendaApplication {

	public static void main(String[] args) {
		SpringApplication.run(CelularesTiendaApplication.class, args);
	}

}
