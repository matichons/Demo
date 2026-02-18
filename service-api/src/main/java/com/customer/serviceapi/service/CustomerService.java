package com.customer.serviceapi.service;

import com.customer.serviceapi.dto.CustomerRequest;
import com.customer.serviceapi.dto.CustomerResponse;
import com.customer.serviceapi.grpc.GrpcClientService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CustomerService {

    private final GrpcClientService grpcClientService;

    public CustomerResponse createCustomer(CustomerRequest request) {
        log.info("Creating customer with business logic");

        // Call gRPC service to verify with 3rd party
        boolean verified = grpcClientService.verifyCustomerWithThirdParty(
            request.getName(),
            request.getEmail()
        );

        if (!verified) {
            throw new RuntimeException("Customer verification failed with 3rd party");
        }

        // Simulate database save (will be handled by service-data via gRPC)
        CustomerResponse response = CustomerResponse.builder()
            .id(System.currentTimeMillis()) // Mock ID
            .name(request.getName())
            .email(request.getEmail())
            .phone(request.getPhone())
            .status("ACTIVE")
            .createdAt(LocalDateTime.now())
            .build();

        log.info("Customer created successfully: {}", response);
        return response;
    }

    public CustomerResponse getCustomer(Long id) {
        log.info("Getting customer by id: {}", id);
        // TODO: Call GraphQL service to get customer data
        return CustomerResponse.builder()
            .id(id)
            .name("Test Customer")
            .email("test@example.com")
            .phone("0812345678")
            .status("ACTIVE")
            .createdAt(LocalDateTime.now())
            .build();
    }

    public List<CustomerResponse> getAllCustomers() {
        log.info("Getting all customers");
        // TODO: Call GraphQL service to get all customers
        List<CustomerResponse> customers = new ArrayList<>();
        customers.add(CustomerResponse.builder()
            .id(1L)
            .name("Test Customer 1")
            .email("test1@example.com")
            .phone("0812345678")
            .status("ACTIVE")
            .createdAt(LocalDateTime.now())
            .build());
        return customers;
    }
}
