package com.app.marcacion.service.impl;

import com.app.marcacion.model.Asistencia;
import com.app.marcacion.model.Empleado;
import com.app.marcacion.repository.IAsistenciaRepository;
import com.app.marcacion.repository.impl.AsistenciaRepositoryImpl;
import com.app.marcacion.service.IAsistenciaService;
import com.app.marcacion.service.IEmpleadoService;
import com.app.marcacion.util.LoggerUtil;
import jakarta.persistence.EntityManager;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

public class AsistenciaServiceImpl implements IAsistenciaService {

    private final IAsistenciaRepository repo;
    private final IEmpleadoService empleadoService; // inyectado
    private final EntityManager em;

    public AsistenciaServiceImpl(EntityManager em, IEmpleadoService empleadoService) {
        this.em = em;
        this.repo = new AsistenciaRepositoryImpl(em);
        this.empleadoService = empleadoService;
    }

    @Override
    public Asistencia marcarEntrada(String nroDocumento) {
        try {
            LoggerUtil.params("nroDocumento", nroDocumento);

            Empleado empleado = empleadoService.buscarPorDocumento(nroDocumento);

            if (empleado == null) {
                throw new IllegalArgumentException("Empleado no encontrado");
            }

            LocalDate hoy = LocalDate.now();
            Optional<Asistencia> existente = repo.buscarPorEmpleadoYFecha(empleado.getId(), hoy);

            if (existente.isPresent()) {
                throw new IllegalArgumentException("Ya se encuentra registrada la entrada para hoy");
            }

            Asistencia a = new Asistencia();
            a.setEmpleado(empleado);
            a.setFecha(hoy);
            a.setHoraEntrada(LocalTime.now());
            a.setHoraSalida(null);
            a.setObservacion(null);

            Asistencia resultado = repo.guardar(a);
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
    public Asistencia marcarSalida(String nroDocumento) {
        try {
            LoggerUtil.params("nroDocumento", nroDocumento);

            Empleado empleado = empleadoService.buscarPorDocumento(nroDocumento);

            if (empleado == null) {
                throw new IllegalArgumentException("Empleado no encontrado");
            }

            LocalDate hoy = LocalDate.now();
            Optional<Asistencia> existente = repo.buscarPorEmpleadoYFecha(empleado.getId(), hoy);

            if (existente.isEmpty()) {
                throw new IllegalArgumentException("No existe una entrada registrada para hoy");
            }

            Asistencia asistencia = existente.get();

            if (asistencia.getHoraSalida() != null) {
                throw new IllegalArgumentException("Ya se encuentra registrada la salida para hoy");
            }

            asistencia.setHoraSalida(LocalTime.now());
            Asistencia resultado = repo.actualizar(asistencia);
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

    public List<Asistencia> buscarAsistenciasPorMes(String nroDocumento, Integer anio, Integer mes) {
        try {
            LoggerUtil.params("nroDocumento", nroDocumento);
            LoggerUtil.params("anio", anio);
            LoggerUtil.params("mes", mes);

            List<Asistencia> asistencias = repo.buscarPorEmpleadoYMes(anio, mes, nroDocumento);
            LoggerUtil.response(asistencias);
            return asistencias;

        } catch (IllegalArgumentException ex) {
            LoggerUtil.validationError(ex);
            throw ex;
        } catch (Exception ex) {
            LoggerUtil.error(ex);
            throw ex;
        }
    }
}
