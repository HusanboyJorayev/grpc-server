package org.example.grpcserver;

import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import demo.DemoServiceGrpc;
import demo.HelloRequest;
import demo.HelloResponse;


@GrpcService
public class DemoServiceImpl extends DemoServiceGrpc.DemoServiceImplBase {

    @Override
    public void sayHello(HelloRequest request, StreamObserver<HelloResponse> responseObserver) {

        String name = request.getName();
        String msg = "Hello, " + name + "!";

        HelloResponse response = HelloResponse.newBuilder()
                .setMessage(msg)
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
