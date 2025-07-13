package tipone.buone.api.vehiclemanagement.validators.annotations;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import tipone.buone.api.vehiclemanagement.validators.constraint.EmailValidator;
import java.lang.annotation.*;

@Documented
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = EmailValidator.class)
public @interface EmailConstraint {
    String message() default "";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
