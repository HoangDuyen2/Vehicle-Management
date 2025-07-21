package tipone.buone.api.vehiclemanagement.validators.annotations;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import tipone.buone.api.vehiclemanagement.validators.constraint.TaxNumberValidator;

import java.lang.annotation.*;

@Documented
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = TaxNumberValidator.class)
public @interface TaxNumberConstraint {
    String message() default "";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}