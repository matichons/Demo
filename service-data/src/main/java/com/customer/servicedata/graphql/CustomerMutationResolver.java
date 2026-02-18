package com.customer.servicedata.graphql;

import com.customer.servicedata.entity.Customer;
import com.customer.servicedata.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.stereotype.Controller;

import java.time.LocalDateTime;

@Controller
@RequiredArgsConstructor
@Slf4j
public class CustomerMutationResolver {

    private final CustomerRepository customerRepository;

    @MutationMapping
    public Customer createCustomer(@Argument CreateCustomerInput input) {
        log.info("GraphQL mutation - create customer: {}", input.getName());

        Customer customer = Customer.builder()
            .name(input.getName())
            .email(input.getEmail())
            .phone(input.getPhone())
            .status(input.getStatus())
            .externalId(input.getExternalId())
            .createdAt(LocalDateTime.now())
            .build();

        return customerRepository.save(customer);
    }

    @MutationMapping
    public Customer updateCustomer(@Argument Long id, @Argument UpdateCustomerInput input) {
        log.info("GraphQL mutation - update customer: {}", id);

        Customer customer = customerRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Customer not found"));

        if (input.getName() != null) customer.setName(input.getName());
        if (input.getEmail() != null) customer.setEmail(input.getEmail());
        if (input.getPhone() != null) customer.setPhone(input.getPhone());
        if (input.getStatus() != null) customer.setStatus(input.getStatus());
        if (input.getExternalId() != null) customer.setExternalId(input.getExternalId());
        customer.setUpdatedAt(LocalDateTime.now());

        return customerRepository.save(customer);
    }

    @MutationMapping
    public Boolean deleteCustomer(@Argument Long id) {
        log.info("GraphQL mutation - delete customer: {}", id);

        if (!customerRepository.existsById(id)) {
            return false;
        }

        customerRepository.deleteById(id);
        return true;
    }
}
