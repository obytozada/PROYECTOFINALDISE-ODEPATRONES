package com.app.marcacion.repository.impl;

import com.app.marcacion.model.TipoDocumento;
import com.app.marcacion.repository.ITipoDocumentoRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class TipoDocumentoRepositoryImpl implements ITipoDocumentoRepository {

    private final EntityManager em;

    public TipoDocumentoRepositoryImpl(EntityManager em) {
        this.em = em;
    }

    @Override
    public List<TipoDocumento> listar() {
        TypedQuery<TipoDocumento> q =
                em.createQuery("SELECT t FROM TipoDocumento t", TipoDocumento.class);
        return q.getResultList();
    }
}