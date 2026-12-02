package eu.zack.customerservice;

import eu.zack.customerservice.domain.Customer;
import eu.zack.customerservice.repositories.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CustomerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(CustomerRepository customerRepository) {
        return args -> {
            customerRepository.save(Customer.builder()
                            .name("Zac")
                            .email("zac@gmail.de")
                    .build());
            customerRepository.save(Customer.builder()
                    .name("Zola")
                    .email("zola@gmail.de")
                    .build());
            customerRepository.save(Customer.builder()
                    .name("Hugo")
                    .email("hugo@gmail.de")
                    .build());
            customerRepository.save(Customer.builder()
                    .name("Jamila")
                    .email("jamila@gmail.de")
                    .build());
        };
    }

}
