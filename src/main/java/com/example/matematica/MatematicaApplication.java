package com.example.matematica;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class })
public class MatematicaApplication {

	public static void main(String[] args) {
		SpringApplication.run(MatematicaApplication.class, args);
	}

}
