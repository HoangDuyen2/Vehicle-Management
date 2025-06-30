    package tipone.buone.api.vehiclemanagement.validators.constraint;

    import jakarta.validation.ConstraintValidator;
    import jakarta.validation.ConstraintValidatorContext;
    import tipone.buone.api.vehiclemanagement.validators.annotations.NotBlankOrEmpty;

    public class NotBlankOrEmptyValidator implements ConstraintValidator<NotBlankOrEmpty, String> {
        @Override
        public boolean isValid(String value, ConstraintValidatorContext context) {
            if (value == null) {
                return true;
            }
            return !value.trim().isEmpty();
        }
    }
