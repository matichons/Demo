package com.customer.serviceapi.grpc;

import com.customer.grpc.thirdparty.ThirdPartyServiceGrpc;
import com.customer.grpc.thirdparty.VerifyCustomerRequest;
import com.customer.grpc.thirdparty.VerifyCustomerResponse;
import lombok.extern.slf4j.Slf4j;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class GrpcClientService {

    @GrpcClient("service-thirdparty")
    private ThirdPartyServiceGrpc.ThirdPartyServiceBlockingStub thirdPartyServiceStub;

    public boolean verifyCustomerWithThirdParty(String name, String email) {
        try {
            log.info("Calling gRPC service to verify customer: {} - {}", name, email);

            VerifyCustomerRequest request = VerifyCustomerRequest.newBuilder()
                .setName(name)
                .setEmail(email)
                .build();

            VerifyCustomerResponse response = thirdPartyServiceStub.verifyCustomer(request);

            log.info("gRPC response - verified: {}, message: {}", response.getVerified(), response.getMessage());

            return response.getVerified();
        } catch (Exception e) {
            log.error("Error calling gRPC service", e);
            return false;
        }
    }
}
