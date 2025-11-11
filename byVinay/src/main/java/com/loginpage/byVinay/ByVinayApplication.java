package com.loginpage.byVinay;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EntityScan(basePackages = "com.loginpage.byVinay")
@Configuration
@EnableJpaRepositories(basePackages = "com.loginpage.byVinay.Repository")
@EnableTransactionManagement
public class ByVinayApplication {

	public static void main(String[] args) {
		SpringApplication.run(ByVinayApplication.class, args);
	}

}
