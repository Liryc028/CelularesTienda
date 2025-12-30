package com.mx.CelularesTienda.Service;

import java.util.List;

import com.mx.CelularesTienda.Dominio.Celulares;

public interface Metodos {
	
	//Crud basico

	// Guardar
	void guardar(Celulares celular);

	// Buscar
	Celulares buscar(Celulares celular);

	// Editar
	void editar(Celulares celular);

	// Eliminar
	void eliminar(Celulares celular);

	// (Listar)
	List<Celulares> listar();

}
