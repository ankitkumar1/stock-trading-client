package com.ankit;

import com.ankit.grpc.StockResponse;
import com.ankit.service.StockTradingClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class StockTradingClientApplication implements CommandLineRunner {

    @Autowired
    private StockTradingClientService stockService;

	public static void main(String[] args) {
		SpringApplication.run(StockTradingClientApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        // Test getStockBySymbol - Unary operation
        StockResponse stockResponse = stockService.getStockBySymbol("CRM");
        System.out.println(stockResponse.getSymbol());
        System.out.println(stockResponse.getPrice()); 
        
        System.out.println("Server streaming test started");
         // Test subscribeStockPrice - Server Streaming
        stockService.subscribeStockPrice("APPL");
    }
}
