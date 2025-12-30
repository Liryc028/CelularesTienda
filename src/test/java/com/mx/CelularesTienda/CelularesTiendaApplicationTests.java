package com.mx.CelularesTienda;

import java.sql.Date;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.mx.CelularesTienda.Dominio.Celulares;
import com.mx.CelularesTienda.Service.Implementacion;

@SpringBootTest
class CelularesTiendaApplicationTests {

	@Autowired
	Implementacion impl;

	Celulares celular = new Celulares();

	@Test
	@Order(1)
	public void guardar() {

		celular.setId(1);
		celular.setMarca("SAMSUNG");
		celular.setModelo("S22");
		celular.setColor("NEGRO");
		celular.setCapacidad(128);
		celular.setSo("ANDROID");
		celular.setCantidad(20);
		celular.setPrecio(10000.0);
		celular.setFechaVenta(new Date(1996, 04, 01));
		impl.guardar(celular);

	}

	@Test
	@Order(2)
	public void buscaId() {
		celular.setId(1);
		Celulares celBuscar = impl.buscar(celular);
		System.out.println("Se econtro el celular: " + celBuscar);

	}

	@Test
	@Order(3)
	public void editar() {
		celular.setId(1);
		Celulares celEditar = impl.buscar(celular);
		System.out.println("Se editara el celular:" + celEditar);

		celEditar.setColor("Blanco");
		impl.editar(celEditar);
		System.out.println("Se edito el celular: " + celEditar);
	}

	@Test
	@Order(4)
	public void listar() {
		List<Celulares> lista = impl.listar();
		System.out.println("La lista contiene: " + lista);
		assertFalse(lista.isEmpty(), "La lista esta vacia");
	}

	@Test
	@Order(5)
	public void eliminar() {
		celular.setId(2);
		impl.eliminar(celular);
	}

}
