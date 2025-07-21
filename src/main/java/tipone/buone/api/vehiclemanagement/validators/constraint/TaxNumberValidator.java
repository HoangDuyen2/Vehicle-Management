package tipone.buone.api.vehiclemanagement.validators.constraint;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import tipone.buone.api.vehiclemanagement.common.constants.MessageConstant;
import tipone.buone.api.vehiclemanagement.validators.annotations.TaxNumberConstraint;

public class TaxNumberValidator implements ConstraintValidator<TaxNumberConstraint, String> {
    @Override
    public boolean isValid(String taxNumber, ConstraintValidatorContext context){
        if (taxNumber == null)
            return false;
        return taxNumber.matches(MessageConstant.TAX_NUMBER_REGEX);
    }
}