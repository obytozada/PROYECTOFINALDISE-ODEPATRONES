package com.app.marcacion.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.Collection;

public class LoggerUtil {

    private static final Logger log = LoggerFactory.getLogger("APP_LOGGER");

    private LoggerUtil() {
    }

    public static void request(Object entidad) {
        logEntidad("Request", entidad);
    }

    public static void response(Object entidadOLista) {
        logEntidad("Response", entidadOLista);
    }

    public static void params(String titulo, Object valor) {
        String caller = getCallerInfo();
        log.info("Parms | Method: {} | {} = {}", caller, titulo, JsonUtil.toJsonValueAsString(valor));
    }

    public static void error(Throwable t) {
        String caller = getCallerInfo();
        log.error("Parms | Method: {} | Exception: {}", caller, t.getMessage(), t);
    }

    public static void validationError(Throwable t) {
        String caller = getCallerInfo();
        log.warn("Validation | Method: {} | Message: {}", caller, t.getMessage());
    }

    private static void logEntidad(String tipo, Object obj) {
        String caller = getCallerInfo();

        if (obj instanceof Collection<?>) {
            StringBuilder sb = new StringBuilder();
            for (Object item : (Collection<?>) obj) {
                sb.append(JsonUtil.toJsonValueAsString(item)).append("\n");
            }
            log.info("{} | Method: {} | List:\n{}", tipo, caller, sb.toString());
        } else {
            log.info("{} | Method: {} | Body:\n{}", tipo, caller, JsonUtil.toJsonValueAsString(obj));
        }
    }

    private static String getCallerInfo() {
        StackTraceElement[] stack = Thread.currentThread().getStackTrace();
        for (StackTraceElement element : stack) {
            if (!element.getClassName().equals(LoggerUtil.class.getName())
                    && !element.getClassName().startsWith("java.lang.Thread")) {
                return element.getClassName() + "." + element.getMethodName() + "(" + element.getLineNumber() + ")";
            }
        }
        return "UnknownCaller";
    }
}
