package com.example.playtimeservice.grpc;

import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import playtime.GetPlaytimeRequest;
import playtime.GetPlaytimeResponse;
import playtime.PlaytimeResponse;
import playtime.PlaytimeServiceGrpc;

@GrpcService
public class PlaytimeGrpcService extends PlaytimeServiceGrpc.PlaytimeServiceImplBase {
    private static final Logger log = LoggerFactory.getLogger(PlaytimeGrpcService.class);

    @Override
    public void createPlaytimeRecord(
            playtime.PlaytimeRequest playtimeRequest, StreamObserver<PlaytimeResponse> responseObserve) {

        log.info("createPlaytimeRecord {}", playtimeRequest.toString());

        // Business log - e.g. save to database, perform calculates etc
        PlaytimeResponse response = PlaytimeResponse.newBuilder()
                .setRecordId("12345")
                .setStatus("ACTIVE")
                .build();

        responseObserve.onNext(response);
        responseObserve.onCompleted();
    }

    @Override
    public void getPlaytimeRecord(
            GetPlaytimeRequest getPlaytimeRequest, StreamObserver<GetPlaytimeResponse> responseObserver
    ) {
        log.info("getPlaytimeRecord {}", getPlaytimeRequest.toString());

        GetPlaytimeResponse response = GetPlaytimeResponse.newBuilder()
                .setGameId(getPlaytimeRequest.getGameId())
                .setMinutes(120)
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
