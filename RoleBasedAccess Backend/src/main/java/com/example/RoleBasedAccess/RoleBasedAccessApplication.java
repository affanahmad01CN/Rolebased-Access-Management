package com.example.RoleBasedAccess;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan("com.example.RoleBasedAccess.Model")
@EnableJpaRepositories("com.example.RoleBasedAccess.Repo")
@ComponentScan(basePackages = "com.example.RoleBasedAccess")
public class RoleBasedAccessApplication {

	public static void main(String[] args) {
		SpringApplication.run(RoleBasedAccessApplication.class, args);
	}
}
