package eu.zack.customerservice.graphql;

import eu.zack.customerservice.domain.Customer;
import eu.zack.customerservice.repositories.CustomerRepository;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class CustomerQraphQLService {
    private final CustomerRepository customerRepository;

    public CustomerQraphQLService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @QueryMapping
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    @QueryMapping("/{customerId}")
    public Customer getCustomerById(@Argument Long customerId) {
        return customerRepository.findById(customerId).orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    @MutationMapping("/save")
    public Customer saveCustomer(@Argument CustomerDTO customerDTO)
    {
        Customer customer = Customer.builder().
                name(customerDTO.name()).email(customerDTO.email()).build();
        return customerRepository.save(customer);
    }
}

record CustomerDTO(String name, String email) {}