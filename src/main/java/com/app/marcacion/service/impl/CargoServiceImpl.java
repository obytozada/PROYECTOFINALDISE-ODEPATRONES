package com.app.marcacion.service.impl;

import com.app.marcacion.model.Cargo;
import com.app.marcacion.repository.ICargoRepository;
import com.app.marcacion.repository.impl.CargoRepositoryImpl;
import com.app.marcacion.service.ICargoService;
import com.app.marcacion.util.LoggerUtil;
import jakarta.persistence.EntityManager;

import java.util.List;

public class CargoServiceImpl implements ICargoService {

    private final ICargoRepository repo;
    private final EntityManager em;

    public CargoServiceImpl(EntityManager em) {
        this.em = em;
        this.repo = new CargoRepositoryImpl(em);
    }

    @Override
    public List<Cargo> listar() {
        try {
            List<Cargo> lista = repo.listar();
            LoggerUtil.response(lista);
            return lista;
        } catch (Exception ex) {
            LoggerUtil.error(ex);
            throw ex;
        }
    }
}
