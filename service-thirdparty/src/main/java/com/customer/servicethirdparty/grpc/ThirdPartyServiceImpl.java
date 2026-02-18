package com.customer.servicethirdparty.grpc;

import com.customer.grpc.thirdparty.VerifyCustomerRequest;
import com.customer.grpc.thirdparty.VerifyCustomerResponse;
import com.customer.servicethirdparty.service.ThirdPartyApiService;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
@RequiredArgsConstructor
@Slf4j
public class ThirdPartyServiceImpl extends com.customer.grpc.thirdparty.ThirdPartyServiceGrpc.ThirdPartyServiceImplBase {

    private final ThirdPartyApiService thirdPartyApiService;

    @Override
    public void verifyCustomer(VerifyCustomerRequest request,
                               StreamObserver<VerifyCustomerResponse> responseObserver) {
        log.info("gRPC request - verify customer: {} - {}", request.getName(), request.getEmail());

        try {
            // Internal verification logic
            boolean verified = internalVerify(request.getName(), request.getEmail());

            VerifyCustomerResponse response = VerifyCustomerResponse.newBuilder()
                .setVerified(verified)
                .setMessage(verified ? "Customer verified internally" : "Verification failed")
                .build();

            responseObserver.onNext(response);
            responseObserver.onCompleted();

        } catch (Exception e) {
            log.error("Error verifying customer", e);
            responseObserver.onError(e);
        }
    }

    @Override
    public void verifyCustomerWithExternal(VerifyCustomerRequest request,
                                          StreamObserver<VerifyCustomerResponse> responseObserver) {
        log.info("gRPC request - verify customer with external API: {} - {}", request.getName(), request.getEmail());

        try {
            // Call external 3rd party API
            ThirdPartyApiService.VerificationResult result =
                thirdPartyApiService.verifyWithExternalApi(request.getName(), request.getEmail());

            VerifyCustomerResponse response = VerifyCustomerResponse.newBuilder()
                .setVerified(result.isVerified())
                .setMessage(result.getMessage())
                .setExternalId(result.getExternalId())
                .build();

            responseObserver.onNext(response);
            responseObserver.onCompleted();

        } catch (Exception e) {
            log.error("Error verifying customer with external API", e);
            responseObserver.onError(e);
        }
    }

    private boolean internalVerify(String name, String email) {
        // Mock internal verification logic
        return name != null && !name.isBlank()
            && email != null && email.contains("@");
    }
}
