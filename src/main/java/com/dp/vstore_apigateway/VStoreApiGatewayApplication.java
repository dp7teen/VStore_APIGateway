package com.dp.vstore_apigateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class VStoreApiGatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(VStoreApiGatewayApplication.class, args);
    }

}
