package com.ankit.service;

import com.ankit.grpc.StockRequest;
import com.ankit.grpc.StockResponse;
import com.ankit.grpc.StockTradingServiceGrpc;

import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;

@Service
public class StockTradingClientService {

    @GrpcClient("stockService")
    private StockTradingServiceGrpc.StockTradingServiceBlockingStub serviceBlockingStub;

    public StockResponse getStockBySymbol(String symbol){
        StockRequest stockRequest = StockRequest.newBuilder().setStockSymbol(symbol).build();
        return serviceBlockingStub.getStockPrice(stockRequest);
    }

    @GrpcClient("stockStreamingService")
    private StockTradingServiceGrpc.StockTradingServiceStub serviceStub;

    public void subscribeStockPrice(String symbol){
        StockRequest stockRequest = StockRequest.newBuilder().setStockSymbol(symbol).build();
        serviceStub.subscribeStockPrice(stockRequest, new StreamObserver<StockResponse>() {
            @Override
            public void onNext(StockResponse response){
                System.out.println("Symbol : "+response.getSymbol()+", Price: "+response.getPrice()+", Updated Date :"+response.getTimestamp());
            }

            @Override
            public void onError(Throwable e){

            }

            @Override
            public void onCompleted(){
                System.out.println("***** DONE *****");
            }
        });
    }
}
