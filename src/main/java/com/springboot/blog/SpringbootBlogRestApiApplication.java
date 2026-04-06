package com.springboot.blog;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@OpenAPIDefinition(
		info = @Info(
				title = "Spring Boot Blog App REST APIs",
				description = "Spring boot blog app REST APIs Documentation",
				version = "v1.0",
				contact = @Contact(
						name = "Nitesh Shukla",
						email = "shuklan640@gmail.com",
						url = "https://www.blogApp.net"
				),
				license = @License(
						name = "Apache 2.0",
						url = "https://www.blogApp.net/linces"
				)
		),
		externalDocs = @ExternalDocumentation(
				description = "spring boot bllog application Documentation",
				url = "https://github.com/"
		)
)
public class SpringbootBlogRestApiApplication {

	@Bean
	public ModelMapper modelMapper()
	{
		return  new ModelMapper();
	}

	public static void main(String[] args)
	{

		SpringApplication.run(SpringbootBlogRestApiApplication.class, args);
		System.out.println("Hello REST API Developer!");
		System.out.println("The database tables has been created!");


	}

}
