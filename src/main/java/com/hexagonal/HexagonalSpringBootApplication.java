package com.hexagonal;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.hexagonal.dominio.UsuarioService;

@SpringBootApplication
public class HexagonalSpringBootApplication {

	public static void main(String[] args) {
		SpringApplication.run(HexagonalSpringBootApplication.class, args);
	}
	
	@Bean
	public CommandLineRunner ejecutarPrueba(UsuarioService app) {
		return args -> {
			// Spring Boot inyecta automáticamente el servicio con su adaptador ya conectado
			app.crearUsuario("Ana");
			app.crearUsuario("Maria");
			app.crearUsuario("Juan");
			app.crearUsuario("Pedro");
			app.crearUsuario("Yudy");
			
			app.mostrarUsuario("Ana");
		};
	}

}
//http://localhost:8081/usuario?nombre=Ana
//http://localhost:8081/usuario/crear?nombre=Carlos
//http://localhost:8081/usuario?nombre=Carlos
