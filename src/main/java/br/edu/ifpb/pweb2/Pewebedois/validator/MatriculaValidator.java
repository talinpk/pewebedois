package br.edu.ifpb.pweb2.Pewebedois.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class MatriculaValidator implements ConstraintValidator<Matricula, String> {
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) return false;
        // Verifica se só tem números e tem pelo menos 8 dígitos
        return value.matches("\\d+") && value.length() >= 8;
    }
}