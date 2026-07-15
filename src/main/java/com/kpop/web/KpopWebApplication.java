package com.kpop.web;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de entrada de la aplicacion Java Web.
 * Spring Boot trae un servidor Tomcat embebido, por lo que no hace
 * falta instalar ni configurar un servidor aparte.
 */
@SpringBootApplication
public class KpopWebApplication {
    public static void main(String[] args) {
        SpringApplication.run(KpopWebApplication.class, args);
    }
}
