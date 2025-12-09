package com.app.marcacion.adapter;

import com.app.marcacion.model.Empleado;
import com.app.marcacion.util.AppUtil;
import java.io.FileWriter;
import java.util.List;

public class EmpleadoCSVAdapter implements IExportador<Empleado> {

    @Override
    public void exportar(List<Empleado> lista, String rutaArchivo) throws Exception {
        try (FileWriter writer = new FileWriter(rutaArchivo)) {
            writer.append("ID,Nombres,Apellidos,TipoDocumento,NroDocumento,Genero,Correo,Telefono,Direccion,Cargo,FechaNacimiento,FechaIngreso\n");

            for (Empleado e : lista) {
                writer.append(e.getId().toString()).append(",")
                      .append(e.getNombres()).append(",")
                      .append(e.getApellidoPaterno()).append(" ").append(e.getApellidoMaterno()).append(",")
                      .append(e.getTipoDocumento() != null ? e.getTipoDocumento().getDescripcion() : "").append(",")
                      .append(e.getNroDocumento()).append(",")
                      .append(e.getGenero()).append(",")
                      .append(e.getCorreoElectronico()).append(",")
                      .append(e.getTelefono()).append(",")
                      .append(e.getDireccion()).append(",")
                      .append(e.getCargo() != null ? e.getCargo().getDescripcion() : "").append(",")
                      .append(AppUtil.format(e.getFechaNacimiento())).append(",")
                      .append(AppUtil.format(e.getFechaIngreso())).append("\n");
            }

            writer.flush();
        }
    }
}