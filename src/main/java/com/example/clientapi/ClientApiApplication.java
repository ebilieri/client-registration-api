package com.example.clientapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principal da aplicação Spring Boot
 * API REST para cadastro de clientes
 */
@SpringBootApplication
public class ClientApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(ClientApiApplication.class, args);
        System.out.println("🚀 API de Cadastro de Clientes iniciada com sucesso!");
        System.out.println("📝 Acesse: http://localhost:8080/clientes");
    }
}
