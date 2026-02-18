package com.customer.servicedata.graphql;

import com.customer.servicedata.entity.Customer;
import com.customer.servicedata.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@RequiredArgsConstructor
@Slf4j
public class CustomerQueryResolver {

    private final CustomerRepository customerRepository;

    @QueryMapping
    public Customer customer(@Argument Long id) {
        log.info("GraphQL query - get customer by id: {}", id);
        return customerRepository.findById(id).orElse(null);
    }

    @QueryMapping
    public Customer customerByEmail(@Argument String email) {
        log.info("GraphQL query - get customer by email: {}", email);
        return customerRepository.findByEmail(email).orElse(null);
    }

    @QueryMapping
    public Customer customerByExternalId(@Argument String externalId) {
        log.info("GraphQL query - get customer by external id: {}", externalId);
        return customerRepository.findByExternalId(externalId).orElse(null);
    }

    @QueryMapping
    public List<Customer> allCustomers() {
        log.info("GraphQL query - get all customers");
        return customerRepository.findAll();
    }
}
