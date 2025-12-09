package com.app.marcacion.adapter;

import java.util.List;

public interface IExportador<T> {

    void exportar(List<T> lista, String rutaArchivo) throws Exception;
}
