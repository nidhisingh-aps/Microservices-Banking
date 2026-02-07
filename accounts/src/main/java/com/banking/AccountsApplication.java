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
						name = "Bikesh Kumar Sharma",
						email = "bikesh@1234",
						url = "https://github.com/Bikesh-Sharma/"
				),
				license = @License(
						name = "Apache 2.0",
						url = "https://github.com/Bikesh-Sharma/"
				)
		),
		externalDocs = @ExternalDocumentation(
				description = "Account Microservice REST API DOCUMENTATION",
				url = "https://github.com/Bikesh-Sharma/"
		)

)
public class AccountsApplication {

	public static void main(String[] args) {
		SpringApplication.run(AccountsApplication.class, args);
		System.out.println("Accounts Application Started......");
	}

}
