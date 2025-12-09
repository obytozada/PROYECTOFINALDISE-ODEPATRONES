package com.app.marcacion.locator;

import com.app.marcacion.config.JPAUtil;
import com.app.marcacion.service.ICargoService;
import com.app.marcacion.service.ITipoDocumentoService;
import com.app.marcacion.service.IEmpleadoService;
import com.app.marcacion.service.IAsistenciaService;
import com.app.marcacion.service.impl.CargoServiceImpl;
import com.app.marcacion.service.impl.TipoDocumentoServiceImpl;
import com.app.marcacion.service.impl.EmpleadoServiceImpl;
import com.app.marcacion.service.impl.AsistenciaServiceImpl;
import com.app.marcacion.validation.impl.EmpleadoValidador;
import jakarta.persistence.EntityManager;

public class ServiceLocator {

    private static ITipoDocumentoService tipoDocumentoService;
    private static IEmpleadoService empleadoService;
    private static ICargoService cargoService;
    private static IAsistenciaService asistenciaService;

    private ServiceLocator() {
    }

    public static ITipoDocumentoService getTipoDocumentoService() {
        if (tipoDocumentoService == null) {
            EntityManager em = JPAUtil.getEntityManager();
            tipoDocumentoService = new TipoDocumentoServiceImpl(em);
        }
        return tipoDocumentoService;
    }

    public static IEmpleadoService getEmpleadoService() {
        if (empleadoService == null) {
            EntityManager em = JPAUtil.getEntityManager();
            empleadoService = new EmpleadoServiceImpl(em, new EmpleadoValidador());
        }
        return empleadoService;
    }

    public static ICargoService getCargoService() {
        if (cargoService == null) {
            EntityManager em = JPAUtil.getEntityManager();
            cargoService = new CargoServiceImpl(em);
        }
        return cargoService;
    }

    public static IAsistenciaService getAsistenciaService() {
        if (asistenciaService == null) {
            EntityManager em = JPAUtil.getEntityManager();
            asistenciaService = new AsistenciaServiceImpl(em, getEmpleadoService());
        }
        return asistenciaService;
    }
}
