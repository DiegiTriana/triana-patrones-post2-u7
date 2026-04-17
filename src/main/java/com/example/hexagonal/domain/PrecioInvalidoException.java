package com.example.hexagonal.domain;

public class PrecioInvalidoException extends RuntimeException {

    public PrecioInvalidoException(String message) {
        super(message);
    }
}
