package com.dries.joggerapi.util;

public class ClubNotFoundException extends RuntimeException {
    public ClubNotFoundException(Long id) {
        super("Club with id " + id + " not found.");
    }
}
