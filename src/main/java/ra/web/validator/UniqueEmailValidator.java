package ra.web.validator;

import org.springframework.beans.factory.annotation.Autowired;
import ra.web.service.ICustomerService;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class UniqueEmailValidator implements ConstraintValidator<UniqueEmail, String> {
    @Autowired
    private ICustomerService customerService;
    @Override
    public boolean isValid(String email, ConstraintValidatorContext context) {
        return email !=null && !customerService.checkEmailIsExist(email);
    }
}
