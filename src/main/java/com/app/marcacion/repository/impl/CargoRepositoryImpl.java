package com.app.marcacion.repository.impl;

import com.app.marcacion.model.Cargo;
import com.app.marcacion.repository.ICargoRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;

public class CargoRepositoryImpl implements ICargoRepository {

    private final EntityManager em;

    public CargoRepositoryImpl(EntityManager em) {
        this.em = em;
    }

    @Override
    public List<Cargo> listar() {
        return em.createQuery("SELECT c FROM Cargo c", Cargo.class)
                .getResultList();
    }
}
