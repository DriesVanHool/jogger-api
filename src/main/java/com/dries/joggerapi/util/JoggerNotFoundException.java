package com.dries.joggerapi.util;

public class JoggerNotFoundException extends RuntimeException {
    public JoggerNotFoundException(Long id) {
        super("Jogger with id " + id + " not found.");
    }
}
