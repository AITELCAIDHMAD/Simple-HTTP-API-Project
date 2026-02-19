package com.http.api.hello_api.service;

import org.springframework.stereotype.Service;

@Service
public class HelloService {

    public String validateAndFormatName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name parameter is required");
        }

        char firstLetter = name.trim().charAt(0);
        char upperFirstLetter = Character.toUpperCase(firstLetter);

        if (!Character.isLetter(upperFirstLetter)) {
            throw new IllegalArgumentException("Name must start with a letter");
        }

        if (upperFirstLetter >= 'N' && upperFirstLetter <= 'Z') {
            throw new IllegalArgumentException("Invalid Input");
        }

        return capitalizeFirstLetter(name.trim());
    }

    private String capitalizeFirstLetter(String name) {
        if (name.isEmpty()) {
            return name;
        }
        return Character.toUpperCase(name.charAt(0)) + name.substring(1).toLowerCase();
    }
}
