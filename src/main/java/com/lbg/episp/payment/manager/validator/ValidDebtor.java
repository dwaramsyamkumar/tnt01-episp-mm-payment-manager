package com.lbg.episp.payment.manager.validator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = DebtorValidator.class)
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidDebtor {
    String message() default "If any of accountNumber, sortCode, or accountType is provided, all must be provided. Missing: {missingFields}";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

}