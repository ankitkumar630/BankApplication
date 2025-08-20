package com.dev.accounts.accounts;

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
                title = "Accounts MS REST API documentation",
                description = "Bank accounts MS",
                version = "v1",
                contact = @Contact(
                        name ="Ankit Gupta",
                        email ="ankitkumar630@gmail.com",
                        url = "https://google.com"
                ),
                license = @License(
                        name ="Apache 2.0",
                        url ="apache.com"
                )
        ),
        externalDocs = @ExternalDocumentation(
                description = "Accounts MS",
                url = "https://google.com"
        )
)
public class AccountsApplication {

	public static void main(String[] args) {
		SpringApplication.run(AccountsApplication.class, args);
	}

}
