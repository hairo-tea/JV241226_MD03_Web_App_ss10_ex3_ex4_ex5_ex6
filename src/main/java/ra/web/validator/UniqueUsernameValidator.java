package ra.web.validator;

import org.springframework.beans.factory.annotation.Autowired;
import ra.web.service.ICustomerService;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class UniqueUsernameValidator implements ConstraintValidator< UniqueUserName, String> {
    @Autowired
    private ICustomerService customerService;

    @Override
    public boolean isValid(String username, ConstraintValidatorContext context) {
        return username != null && !customerService.checkUsernameIsExist(username);
    }

}
