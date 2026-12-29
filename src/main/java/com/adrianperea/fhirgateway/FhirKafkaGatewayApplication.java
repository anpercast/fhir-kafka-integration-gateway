package com.adrianperea.fhirgateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FhirKafkaGatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(FhirKafkaGatewayApplication.class, args);
	}

}
