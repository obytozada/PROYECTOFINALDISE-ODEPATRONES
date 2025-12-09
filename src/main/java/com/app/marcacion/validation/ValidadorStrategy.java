package com.app.marcacion.validation;

public interface ValidadorStrategy<T> {

    void validar(T objeto) throws IllegalArgumentException;
}
