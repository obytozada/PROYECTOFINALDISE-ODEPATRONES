package com.app.marcacion.repository;

import com.app.marcacion.model.Asistencia;
import java.time.LocalDate;
import java.util.Optional;
import java.util.List;

public interface IAsistenciaRepository {

    Asistencia guardar(Asistencia a);

    Asistencia actualizar(Asistencia a);

    Optional<Asistencia> buscarPorEmpleadoYFecha(Integer idEmpleado, LocalDate fecha);

    List<Asistencia> listar();

    List<Asistencia> buscarPorEmpleadoYMes(Integer anio, Integer mes, String nroDocumento);
}
