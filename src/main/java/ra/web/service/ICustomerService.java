package ra.web.service;

import ra.web.dto.CustomerDTO;
import ra.web.dto.CustomerUpdateDTO;
import ra.web.entity.Customer;

import java.util.List;

public interface ICustomerService {
    boolean checkUsernameIsExist(String username);

    boolean checkEmailIsExist(String email);

    boolean checkPhoneIsExist(String phone);

    List<Customer> getCustomers();

    boolean addCustomer(CustomerDTO customerDTO);

    boolean updateCustomer(Long id, CustomerUpdateDTO customerUpdateDTO);

    String deleteCustomer(Long id);

    Customer findCustomerById(Long id);

    Customer convertCustomerDTOToCustomer(CustomerDTO customerDTO);

    Customer convertCustomerUpdateDTOToCustomer(CustomerUpdateDTO customerUpdateDTO);

    CustomerUpdateDTO convertCustomerToCustomerDTO(Customer customer);

}
