package com.app.marcacion.service.impl;

import com.app.marcacion.model.TipoDocumento;
import com.app.marcacion.repository.ITipoDocumentoRepository;
import com.app.marcacion.repository.impl.TipoDocumentoRepositoryImpl;
import com.app.marcacion.service.ITipoDocumentoService;
import com.app.marcacion.util.LoggerUtil;
import jakarta.persistence.EntityManager;

import java.util.List;

public class TipoDocumentoServiceImpl implements ITipoDocumentoService {

    private final ITipoDocumentoRepository repo;
    private final EntityManager em;

    public TipoDocumentoServiceImpl(EntityManager em) {
        this.em = em;
        this.repo = new TipoDocumentoRepositoryImpl(em);
    }

    @Override
    public List<TipoDocumento> listar() {
        try {
            List<TipoDocumento> lista = repo.listar();
            LoggerUtil.response(lista);
            return lista;
        } catch (Exception ex) {
            LoggerUtil.error(ex);
            throw ex;
        }
    }
}
