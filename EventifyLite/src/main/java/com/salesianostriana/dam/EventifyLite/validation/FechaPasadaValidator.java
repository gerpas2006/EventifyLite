package com.salesianostriana.dam.EventifyLite.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.time.LocalDate;

public class FechaPasadaValidator implements ConstraintValidator<FechaPasada, LocalDate>{

    private String fechaInicio;
    private String fechaFin;

    @Override
    public void initialize(FechaPasada constraintAnnotation) {
        fechaInicio = constraintAnnotation.fechaInicio();
        fechaFin = constraintAnnotation.fechaFin();
    }

    @Override
    public boolean isValid(LocalDate localDate, ConstraintValidatorContext constraintValidatorContext) {
        if (localDate == null) {
            return true;
        }

        LocalDate inicio = LocalDate.parse(fechaInicio);
        LocalDate fin = LocalDate.parse(fechaFin);
        return localDate.isAfter(inicio) && localDate.isBefore(fin);
    }
}
