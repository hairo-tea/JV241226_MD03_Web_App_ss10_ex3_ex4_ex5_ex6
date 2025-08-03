package ra.web.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.web.dto.CustomerDTO;
import ra.web.dto.CustomerUpdateDTO;
import ra.web.entity.Customer;
import ra.web.entity.Role;
import ra.web.repository.CustomerRepository;

import javax.transaction.Transactional;
import java.util.List;

@Service
@Transactional
public class CustomerServiceImpl implements ICustomerService {
    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public boolean checkUsernameIsExist(String username) {
        return customerRepository.checkUsernameIsExist(username);
    }

    @Override
    public boolean checkEmailIsExist(String email) {
        return customerRepository.checkEmailIsExist(email);
    }

    @Override
    public boolean checkPhoneIsExist(String phone) {
        return customerRepository.checkPhoneIsExist(phone);
    }

    @Override
    public List<Customer> getCustomers() {
        return customerRepository.findAll();
    }

    @Override
    public boolean addCustomer(CustomerDTO customerDTO) {
        Customer customer = convertCustomerDTOToCustomer(customerDTO);
        return customerRepository.save(customer);
    }

    @Override
    public boolean updateCustomer(Long id, CustomerUpdateDTO customerUpdateDTO) {
        Customer customer = convertCustomerUpdateDTOToCustomer(customerUpdateDTO);
        customer.setId(id);
        return customerRepository.save(customer);
    }

    @Override
    public String deleteCustomer(Long id) {
        Customer customer = findCustomerById(id);
        if (customer != null) {
            if (customer.getRole().toString().equals("ADMIN")) {
                return "Không thể xóa admin";
            } else {
                customerRepository.delete(id);
                return "Xoá thành công";
            }
        } else {
            return "Không tồn tại khách hàng này";
        }
    }

    @Override
    public Customer findCustomerById(Long id) {
        return customerRepository.findById(id);
    }

    //Convert từ CustomerDTO → Customer : thêm mới
    @Override
    public Customer convertCustomerDTOToCustomer(CustomerDTO customerDTO) {
        return Customer
                .builder()
                .username(customerDTO.getUsername())
                .email(customerDTO.getEmail())
                .phone(customerDTO.getPhone())
                .password(customerDTO.getPassword())
                .status(customerDTO.getStatus())
                .role(customerDTO.getRole())
                .build();
    }

    //Convert từ CustomerUpdateDTO → Customer: khi cập nhật
    @Override
    public Customer convertCustomerUpdateDTOToCustomer(CustomerUpdateDTO customerUpdateDTO) {
        return Customer.builder()
                .username(customerUpdateDTO.getUsername())
                .email(customerUpdateDTO.getEmail())
                .phone(customerUpdateDTO.getPhone())
                .password(customerUpdateDTO.getPassword())
                .status(customerUpdateDTO.getStatus())
                .role(customerUpdateDTO.getRole())
                .build();
    }

    //Convert từ Customer → CustomerUpdateDTO: khi hiển thị form chỉnh sửa
    @Override
    public CustomerUpdateDTO convertCustomerToCustomerDTO(Customer customer) {
        return CustomerUpdateDTO.builder()
                .username(customer.getUsername())
                .email(customer.getEmail())
                .phone(customer.getPhone())
                .password(customer.getPassword())
                .status(customer.getStatus())
                .role(customer.getRole())
                .build();
    }
}
