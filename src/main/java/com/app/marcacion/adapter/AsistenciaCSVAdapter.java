package com.app.marcacion.adapter;

import com.app.marcacion.model.Asistencia;
import com.app.marcacion.util.AppUtil;
import java.io.FileWriter;
import java.util.List;

public class AsistenciaCSVAdapter implements IExportador<Asistencia> {

    @Override
    public void exportar(List<Asistencia> lista, String rutaArchivo) throws Exception {
        try (FileWriter writer = new FileWriter(rutaArchivo)) {
            writer.append("Fecha,HoraEntrada,HoraSalida,Observacion,Empleado\n");

            for (Asistencia a : lista) {
                writer.append(AppUtil.format(a.getFecha())).append(",")
                        .append(a.getHoraEntrada() != null ? a.getHoraEntrada().toString() : "").append(",")
                        .append(a.getHoraSalida() != null ? a.getHoraSalida().toString() : "").append(",")
                        .append(a.getObservacion() != null ? a.getObservacion() : "").append(",")
                        .append(a.getEmpleado() != null ? (a.getEmpleado().getNombres() + " " + a.getEmpleado().getApellidoPaterno() + " " + a.getEmpleado().getApellidoMaterno()) : "")
                        .append("\n");
            }

            writer.flush();
        }
    }
}
