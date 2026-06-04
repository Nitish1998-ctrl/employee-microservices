package com.example.Employee;

import com.example.grpc.EmployeeValidationServiceGrpc;
import com.example.grpc.ValidateEmployeeRequest;
import com.example.grpc.ValidateEmployeeResponse;
import com.example.repository.EmployeeRepository;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
@RequiredArgsConstructor
public class EmployeeValidationGrpcService
        extends EmployeeValidationServiceGrpc.EmployeeValidationServiceImplBase{

    private final EmployeeRepository employeeRepository;

    @Override
    public void validateEmployee(
            ValidateEmployeeRequest request,
            StreamObserver<ValidateEmployeeResponse> responseObserver
    ) {
        System.out.println(
                "gRPC Request Received : "
                        + request.getEmployeeId()
        );

        boolean exists =
                employeeRepository.existsById(
                        request.getEmployeeId()
                );

        ValidateEmployeeResponse response =
                ValidateEmployeeResponse.newBuilder()
                        .setValid(exists)
                        .build();

        responseObserver.onNext(response);

        responseObserver.onCompleted();
    }

}
