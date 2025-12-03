package br.edu.ifpb.pweb2.Pewebedois.validator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = MatriculaValidator.class)
@Target({ElementType.METHOD, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface Matricula {
    String message() default "Matrícula inválida (deve conter apenas números)";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}