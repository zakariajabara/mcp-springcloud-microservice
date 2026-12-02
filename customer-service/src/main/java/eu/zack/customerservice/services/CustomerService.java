package eu.zack.customerservice.services;

import eu.zack.customerservice.domain.Customer;
import eu.zack.customerservice.rest.CustomerRestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

public class CustomerService {

    private final CustomerRestController customerRestController;

    public CustomerService(CustomerRestController customerRestController) {
        this.customerRestController = customerRestController;
    }

    public List<Customer> getAllCustomers() {
        return customerRestController.getAllCustomers();
    }

    public Customer getCustomer(Long customerId) {
        return customerRestController.getCustomer(customerId);
    }

    public Customer saveCustomer(Customer customer) {
        return customerRestController.saveCustomer(customer);
    }
}
