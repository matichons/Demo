package com.customer.servicedata.graphql;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateCustomerInput {
    private String name;
    private String email;
    private String phone;
    private String status;
    private String externalId;
}
