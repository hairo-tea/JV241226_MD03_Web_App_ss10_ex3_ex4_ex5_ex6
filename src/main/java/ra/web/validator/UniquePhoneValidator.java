package ra.web.validator;

import org.springframework.beans.factory.annotation.Autowired;
import ra.web.service.ICustomerService;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class UniquePhoneValidator implements ConstraintValidator<UniquePhone, String> {
    @Autowired
    private ICustomerService customerService;
    @Override
    public boolean isValid (String phone, ConstraintValidatorContext context) {
        return phone != null && !customerService.checkPhoneIsExist(phone);
    }
}
