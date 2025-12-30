package com.mx.CelularesTienda.Dao;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.mx.CelularesTienda.Dominio.Celulares;

@Repository
public interface CelularesDao extends CrudRepository<Celulares, Integer> {

}
