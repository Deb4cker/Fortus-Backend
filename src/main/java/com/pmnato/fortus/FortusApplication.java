package com.pmnato.fortus;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

@SpringBootApplication
@OpenAPIDefinition(info = @Info(
		title = "Fortus API",
		version = "v0",
		description = "API REST para gerenciamento de usuários, treinos, exercícios, equipamentos e categorias."
))
public class FortusApplication {

	public static void main(String[] args) {
		SpringApplication.run(FortusApplication.class, args);
	}

}
