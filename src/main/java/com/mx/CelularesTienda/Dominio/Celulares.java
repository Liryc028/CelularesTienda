package com.mx.CelularesTienda.Dominio;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Table(name = "CELULARES_2025")
@Getter
@Setter
public class Celulares {

	// Atributos
	@Id
	int id;
	String marca;
	String modelo;
	String color;
	Integer capacidad;
	String so;
	Integer cantidad;
	Double precio;
	@Column(name = "FECHA_VENTA", columnDefinition = "DATE")
	Date fechaVenta;

}
