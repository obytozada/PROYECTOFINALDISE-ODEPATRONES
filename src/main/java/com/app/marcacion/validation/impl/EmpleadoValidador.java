package com.app.marcacion.validation.impl;

import com.app.marcacion.model.Empleado;
import com.app.marcacion.validation.ValidadorStrategy;

public class EmpleadoValidador implements ValidadorStrategy<Empleado> {

    @Override
    public void validar(Empleado e) {

        if (e.getNombres() == null || e.getNombres().isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }

        if (e.getApellidoPaterno() == null || e.getApellidoPaterno().isBlank()) {
            throw new IllegalArgumentException("El apellido paterno es obligatorio");
        }

        if (e.getApellidoMaterno() == null || e.getApellidoMaterno().isBlank()) {
            throw new IllegalArgumentException("El apellido materno es obligatorio");
        }

        if (e.getTipoDocumento() == null) {
            throw new IllegalArgumentException("El tipo de documento es obligatorio");
        }

        if (e.getNroDocumento() == null || e.getNroDocumento().isBlank()) {
            throw new IllegalArgumentException("El número de documento es obligatorio");
        }

        if (e.getCargo() == null) {
            throw new IllegalArgumentException("El cargo es obligatorio");
        }

        if (e.getGenero() == null || e.getGenero().isBlank()) {
            throw new IllegalArgumentException("El género es obligatorio");
        }

        if (e.getFechaNacimiento() == null) {
            throw new IllegalArgumentException("La fecha de nacimiento es obligatorio");
        }
    }
}
