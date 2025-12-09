package com.app.marcacion.service.impl;

import com.app.marcacion.model.Empleado;
import com.app.marcacion.repository.IEmpleadoRepository;
import com.app.marcacion.repository.impl.EmpleadoRepositoryImpl;
import com.app.marcacion.service.IEmpleadoService;
import com.app.marcacion.util.LoggerUtil;
import com.app.marcacion.validation.ValidadorStrategy;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.time.LocalDateTime;

import java.util.List;

public class EmpleadoServiceImpl implements IEmpleadoService {

    private final IEmpleadoRepository repo;
    private final ValidadorStrategy<Empleado> validador;
    private final EntityManager em;

    public EmpleadoServiceImpl(EntityManager em, ValidadorStrategy<Empleado> validador) {
        this.em = em;
        this.repo = new EmpleadoRepositoryImpl(em);
        this.validador = validador;
    }

    @Override
    public Empleado guardar(Empleado e) {
        try {
            e.setFechaIngreso(LocalDateTime.now());
            LoggerUtil.request(e);
            
            if (repo.existeNroDocumento(e.getNroDocumento(), 0)) {
                throw new IllegalArgumentException("El número de documento ya existe");
            }

            validador.validar(e);
            Empleado resultado = repo.guardar(e);
            LoggerUtil.response(resultado);
            return resultado;
        } catch (IllegalArgumentException ex) {
            LoggerUtil.validationError(ex);
            throw ex;
        } catch (Exception ex) {
            LoggerUtil.error(ex);
            throw ex;
        }
    }

    @Override
    public Empleado actualizar(Empleado e) {
        try {
            LoggerUtil.request(e);

            if (repo.existeNroDocumento(e.getNroDocumento(), e.getId())) {
                throw new IllegalArgumentException("El número de documento ya existe");
            }

            validador.validar(e);
            Empleado resultado = repo.actualizar(e);
            LoggerUtil.response(resultado);
            return resultado;
        } catch (IllegalArgumentException ex) {
            LoggerUtil.validationError(ex);
            throw ex;
        } catch (Exception ex) {
            LoggerUtil.error(ex);
            throw ex;
        }
    }

    @Override
    public void eliminar(Integer id) {
        try {
            LoggerUtil.params("id", id);
            repo.eliminar(id);
            LoggerUtil.response("Eliminado correctamente");
        } catch (Exception ex) {
            LoggerUtil.error(ex);
            throw ex;
        }
    }

    @Override
    public Empleado buscar(Integer id) {
        try {
            LoggerUtil.params("id", id);
            Empleado resultado = repo.buscar(id);
            LoggerUtil.response(resultado);
            return resultado;
        } catch (Exception ex) {
            LoggerUtil.error(ex);
            throw ex;
        }
    }

    @Override
    public List<Empleado> listar() {
        try {
            List<Empleado> lista = repo.listar();
            LoggerUtil.response(lista);
            return lista;
        } catch (Exception ex) {
            LoggerUtil.error(ex);
            throw ex;
        }
    }

    @Override
    public Empleado buscarPorDocumento(String nroDocumento) {
        try {
            Empleado empleado = repo.buscarPorDocumento(nroDocumento);
            LoggerUtil.response(empleado);
            return empleado;
        } catch (Exception ex) {
            LoggerUtil.error(ex);
            throw ex;
        }
    }
}
