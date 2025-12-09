package com.app.marcacion.repository;

import com.app.marcacion.model.Empleado;
import java.util.List;

public interface IEmpleadoRepository {

    Empleado guardar(Empleado e);

    Empleado actualizar(Empleado e);

    void eliminar(Integer id);

    Empleado buscar(Integer id);

    List<Empleado> listar();

    Empleado buscarPorDocumento(String nroDocumento);

    boolean existeNroDocumento(String nroDocumento, int id);
}
