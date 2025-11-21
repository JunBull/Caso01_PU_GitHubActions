package org.example;

public class PasswordValidator {
    public PasswordValidator(){

    }
    // Definimos los caracteres especiales permitidos según el requerimiento
    private final String SPECIAL_CHARACTERS = "!@#$%^&*()_-+={}[]|\\:;\"'<>,.?/";

    public  boolean isValid(String password) {
        // --- Escenario 1: Validación de Nulidad/Vacío ---
        if (password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("La contraseña no puede ser nula o vacía");
        }

        if (password.startsWith(" ") || password.endsWith(" ")) {
            return false;
        }

        // --- Validación de Longitud (Mínimo 8, Máximo 64) ---
        if (password.length() < 8 || password.length() > 64) {
            return false;
        }

        // Variables para rastrear si se cumplen los requisitos
        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        // Recorremos la contraseña carácter por carácter
        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);

            if (Character.isUpperCase(c)) {
                hasUpper = true;
            } else if (Character.isLowerCase(c)) {
                hasLower = true;
            } else if (Character.isDigit(c)) {
                hasDigit = true;
            } else if (SPECIAL_CHARACTERS.indexOf(c) >= 0) {
                hasSpecial = true;
            } else if (c == ' ') {

                if (password.charAt(i - 1) == ' ') {
                    return false; // Doble espacio detectado
                }
            } else {
                // Si el carácter no es ni letra, ni número, ni especial permitido, ni espacio
                return false;
            }
        }

        // Retorna true SOLO si se cumplieron todas las banderas obligatorias
        return hasUpper && hasLower && hasDigit && hasSpecial;
    }
}
