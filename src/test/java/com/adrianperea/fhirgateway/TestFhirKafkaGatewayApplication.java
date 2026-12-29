package com.adrianperea.fhirgateway;

import org.springframework.boot.SpringApplication;

public class TestFhirKafkaGatewayApplication {

	public static void main(String[] args) {
		SpringApplication.from(FhirKafkaGatewayApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
