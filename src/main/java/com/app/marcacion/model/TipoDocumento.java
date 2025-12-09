package com.app.marcacion.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tipo_documento")
@NoArgsConstructor
@AllArgsConstructor
public class TipoDocumento {

    @Id
    @Column(name = "id_tipo_documento")
    private Integer id;

    @Column(nullable = false, length = 45)
    private String descripcion;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
