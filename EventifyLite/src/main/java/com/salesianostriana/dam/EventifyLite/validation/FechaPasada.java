package com.salesianostriana.dam.EventifyLite.validation;


import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import org.springframework.cglib.core.Local;

import java.lang.annotation.*;
import java.time.LocalDate;

@Target({ElementType.METHOD,ElementType.FIELD})
@Constraint(validatedBy = FechaPasadaValidator.class)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface FechaPasada {

    String message() default "La fecha no puede a ver pasado ya";
    Class<?>[] groups() default {};
    Class<? extends Payload> [] payload() default {};

    String fechaInicio();
    String fechaFin();
}
