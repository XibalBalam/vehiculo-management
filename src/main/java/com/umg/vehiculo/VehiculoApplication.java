package com.umg.vehiculo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class VehiculoApplication {

    public static void main(String[] args) {
        SpringApplication.run(VehiculoApplication.class, args);
        System.out.println("=================================================");
        System.out.println("Sistema de Gestion de Vehiculos iniciado");
        System.out.println("Formulario web: http://localhost:8080/vehiculos");
        System.out.println("API REST: http://localhost:8080/api/vehiculos");
        System.out.println("Base de datos H2: http://localhost:8080/h2-console");
        System.out.println("=================================================");
    }
}