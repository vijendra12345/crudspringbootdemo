package com.crudspringbootdemo;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(
		info = @Info(
				title = "Titu API",
				version = "1.0",
				description = "API documentation for managing Titu"
		),
		servers = @Server(url="http://localhost:8080",
		description = "Titu OPEN API url")
)
public class CrudspringbootdemoApplication {

	public static void main(String[] args)
	{
		SpringApplication.run(CrudspringbootdemoApplication.class, args);
		System.out.println("Started....");
	}

}
