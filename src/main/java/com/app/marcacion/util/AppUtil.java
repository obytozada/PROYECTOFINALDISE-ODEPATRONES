package com.app.marcacion.util;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;
import javax.swing.JComboBox;
import javax.swing.JTable;

public class AppUtil {

    private static final DateTimeFormatter FECHA_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter FECHA_HORA_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    private static final DateTimeFormatter HORA_FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss");

    private AppUtil() {
    }

    public static LocalDate toLocalDate(Date date) {
        if (date == null) {
            return null;
        }
        return date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    }

    public static Date toDate(LocalDate localDate) {
        if (localDate == null) {
            return null;
        }
        return Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
    }

    public static String fechaActual() {
        return LocalDate.now().format(FECHA_FORMATTER);
    }

    public static String horaActual() {
        return LocalTime.now().format(HORA_FORMATTER);
    }

    public static <T> T getSelectedItem(List<T> lista, int selectedIndex) {
        if (selectedIndex <= 0) { // índice 0  "::: Seleccione :::"
            return null;
        }
        return lista.get(selectedIndex - 1);
    }

    public static String getSelectedString(JComboBox<String> combo) {
        if (combo.getSelectedIndex() <= 0) {
            return null; // primera opción "::: Seleccione :::"
        }
        return combo.getSelectedItem().toString();
    }

    public static String format(LocalDate fecha) {
        return fecha != null ? fecha.format(FECHA_FORMATTER) : "";
    }

    public static String format(LocalDateTime fechaHora) {
        return fechaHora != null ? fechaHora.format(FECHA_HORA_FORMATTER) : "";
    }

    public static String formatHora(LocalTime hora) {
        return hora != null ? hora.format(HORA_FORMATTER) : "";
    }

    public static void ajustarColumnasTabla(JTable tabla) {
        for (int col = 0; col < tabla.getColumnCount(); col++) {
            int anchoColumna = 50; // ancho mínimo
            for (int row = 0; row < tabla.getRowCount(); row++) {
                Object value = tabla.getValueAt(row, col);
                if (value != null) {
                    int anchoCelda = tabla.getCellRenderer(row, col)
                            .getTableCellRendererComponent(tabla, value, false, false, row, col)
                            .getPreferredSize().width;
                    anchoColumna = Math.max(anchoColumna, anchoCelda);
                }
            }

            Object headerValue = tabla.getColumnModel().getColumn(col).getHeaderValue();
            int anchoHeader = tabla.getTableHeader().getDefaultRenderer()
                    .getTableCellRendererComponent(tabla, headerValue, false, false, 0, col)
                    .getPreferredSize().width;
            anchoColumna = Math.max(anchoColumna, anchoHeader);

            tabla.getColumnModel().getColumn(col).setPreferredWidth(anchoColumna + 10); // +10 para padding
        }
    }

}
