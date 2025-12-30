package com.mx.CelularesTienda.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mx.CelularesTienda.Dao.CelularesDao;
import com.mx.CelularesTienda.Dominio.Celulares;

@Service
public class Implementacion implements Metodos {

	@Autowired
	CelularesDao celularDao;

	@Override
	public void guardar(Celulares celular) {
		celularDao.save(celular);
		System.out.println("Se guardo el celular.");

	}

	@Override
	public Celulares buscar(Celulares celular) {

		return celularDao.findById(celular.getId()).orElse(null);
	}

	@Override
	public void editar(Celulares celular) {
		celularDao.save(celular);
		System.out.println("Se edito el celular.");

	}

	@Override
	public void eliminar(Celulares celular) {
		celularDao.delete(celular);
		System.out.println("Se elimino el celular.");

	}

	@Override
	public List<Celulares> listar() {
		return (List<Celulares>) celularDao.findAll();
	}

}
