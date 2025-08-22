package com.bussiness.rey.leon.plattaform;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(
		scanBasePackages = "com.bussiness.rey.leon.plattaform"
)
public class PlattaformApplication {
	public static void main(String[] args) {
		SpringApplication.run(PlattaformApplication.class, args);
	}
}