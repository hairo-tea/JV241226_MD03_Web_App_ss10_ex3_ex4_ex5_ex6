package ra.web.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ra.web.dto.CustomerDTO;
import ra.web.dto.CustomerUpdateDTO;
import ra.web.entity.Customer;
import ra.web.service.ICustomerService;

import javax.validation.Valid;

@Controller
@RequestMapping("/customers")
public class CustomerController {
    @Autowired
    private ICustomerService customerService;

    @GetMapping
    public String getCustomers(Model model) {
        model.addAttribute("customers", customerService.getCustomers());
        return "customerList";
    }

    @GetMapping("/add")
    public String showAddCustomer(Model model) {
        model.addAttribute("customer", new CustomerDTO());
        return "addCustomer";
    }

    @PostMapping("/add")
    public String addCustomer(
            @Valid @ModelAttribute("customer") CustomerDTO customerDTO,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes,
            Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("customer", customerDTO);
            return "addCustomer";
        }

        boolean result = customerService.addCustomer(customerDTO);

        if (result) {
            redirectAttributes.addFlashAttribute("message", "Customer added successfully");
        } else {
            redirectAttributes.addFlashAttribute("message", "Something went wrong");
        }
        return "redirect:/customers";
    }

    @GetMapping("/edit/{id}")
    public String showEditCustomer(Model model, @PathVariable Long id) {
        Customer customer = customerService.findCustomerById(id);
        if(customer == null) {
            return "redirect:/customers";
        }
        CustomerUpdateDTO customerUpdateDTO = customerService.convertCustomerToCustomerDTO(customer);
        model.addAttribute("customer", customerUpdateDTO);
        return "editCustomer";
    }
    @PostMapping("/edit/{id}")
    public String editCustomer(
            @PathVariable("id") Long id,
            @Valid
            @ModelAttribute("customer")CustomerUpdateDTO updateDTO,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes,
            Model model
    ){
        Customer customer = customerService.findCustomerById(id);
        if(customer != null) {
            if(customerService.checkUsernameIsExist(updateDTO.getUsername())
            && !updateDTO.getUsername().equals(customer.getUsername())) {
                bindingResult.rejectValue("username","error.username", "username is exist");
            }
            if(customerService.checkEmailIsExist(updateDTO.getEmail())
            && !updateDTO.getEmail().equals(customer.getEmail())) {
                bindingResult.rejectValue("email","error.email", "email is exist");
            }
            if(customerService.checkPhoneIsExist(updateDTO.getPhone())
            && !updateDTO.getPhone().equals(customer.getPhone())) {
                bindingResult.rejectValue("phone","error.phone", "phone is exist");
            }
            if (bindingResult.hasErrors()) {
                model.addAttribute("customer", updateDTO);
                return "editCustomer";
            }
            boolean result = customerService.updateCustomer(id,updateDTO);
            if (result) {
                redirectAttributes.addFlashAttribute("message", "Customer updated successfully");
            }else {
                redirectAttributes.addFlashAttribute("message", "Something went wrong");
            }

        }else {
          redirectAttributes.addFlashAttribute("message", "Customer not found");
        }
        return "redirect:/customers";

    }
    @GetMapping("/delete/{id}")
    public String deleteCustomer(Model model, @PathVariable Long id, RedirectAttributes redirectAttributes) {
        customerService.deleteCustomer(id);
        redirectAttributes.addFlashAttribute("message", "Customer deleted successfully");
        return "redirect:/customers";
    }
}
