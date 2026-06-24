package com.banking;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing(auditorAwareRef = "auditAwareImpl")
@OpenAPIDefinition(
		info = @Info(
				title = "ACCOUNTS MICROSERVICE REST API DOCUMENTATION",
				description = "ACCOUNTS MICROSERVICE REST API DOCUMENTATION",
				version = "v1",
				contact = @Contact(
						name = "Nidhi Singh",
						email = "nidhi.202001@gmail.com",
						url = "https://github.com/nidhisingh-aps"
				),
				license = @License(
						name = "Apache 2.0",
						url = "https://github.com/nidhisingh-aps"
				)
		),
		externalDocs = @ExternalDocumentation(
				description = "Account Microservice REST API DOCUMENTATION",
				url = "https://github.com/nidhisingh-aps"
		)

)
public class AccountsApplication {

	public static void main(String[] args) {
		SpringApplication.run(AccountsApplication.class, args);
		System.out.println("Accounts Application Started......");
	}

}
