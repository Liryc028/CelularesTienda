package com.mx.CelularesTienda.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.CelularesTienda.Dominio.Celulares;
import com.mx.CelularesTienda.Service.Implementacion;

@RestController
@RequestMapping(value = "Api/WebService")
@CrossOrigin("*")
public class CelularesWS {

	@Autowired
	Implementacion impl;

	// Endpoint:Guardar
	@PostMapping(value = "guardar")
	public void guardar(@RequestBody Celulares celular) {
		impl.guardar(celular);
	}

	// Endpoint: Buscar
	@PostMapping(value = "buscar")
	public Celulares buscar(@RequestBody Celulares celular) {
		Celulares celBuscar = impl.buscar(celular);
		return celBuscar;
	}

	// Endpoint: Editar
	@PostMapping(value = "editar")
	public void editar(@RequestBody Celulares celular) {
		impl.editar(celular);
	}

	// Endpoint: Eliminar
	@PostMapping(value = "eliminar")
	public void eliminar(@RequestBody Celulares celular) {
		impl.eliminar(celular);
	}

	// Enpoint listar
	@GetMapping(value = "listar")
	public List<Celulares> listar() {
		return impl.listar();
	}

}
