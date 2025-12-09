package com.app.marcacion.service;

import com.app.marcacion.model.Empleado;
import java.util.List;

public interface IEmpleadoService {

    Empleado guardar(Empleado e);

    Empleado actualizar(Empleado e);

    void eliminar(Integer id);

    Empleado buscar(Integer id);

    List<Empleado> listar();

    Empleado buscarPorDocumento(String nroDocumento);
}
