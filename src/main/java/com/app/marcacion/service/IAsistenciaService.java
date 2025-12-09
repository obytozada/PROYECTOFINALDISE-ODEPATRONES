package com.app.marcacion.service;

import com.app.marcacion.model.Asistencia;
import java.util.List;

public interface IAsistenciaService {

    Asistencia marcarEntrada(String nroDocumento);

    Asistencia marcarSalida(String nroDocumento);

    List<Asistencia> buscarAsistenciasPorMes(String nroDocumento, Integer anio, Integer mes);
}
