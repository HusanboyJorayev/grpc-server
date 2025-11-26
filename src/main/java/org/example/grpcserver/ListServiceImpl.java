package org.example.grpcserver;

import io.grpc.stub.StreamObserver;
import list.DemoRequest;
import list.DemoResponse;
import list.ListServiceGrpc;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
public class ListServiceImpl extends ListServiceGrpc.ListServiceImplBase {

    @Override
    public void getList(DemoRequest request, StreamObserver<DemoResponse> responseObserver) {

        int id = request.getId();

        // Bir DemoResponse yaratamiz
        DemoResponse.Builder responseBuilder = DemoResponse.newBuilder();

        for (int i = 1; i <= id; i++) {
            responseBuilder.addMessage("ID: " + i);
        }

        // Bitta response yuboramiz
        responseObserver.onNext(responseBuilder.build());
        responseObserver.onCompleted();
    }

}
