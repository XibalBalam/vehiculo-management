package com.umg.vehiculo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "vehiculos")
public class Vehiculo {
    
    @Id
    @Column(name = "placa", unique = true)
    @NotBlank(message = "La placa no puede estar vacía")
    private String placa;
    
    @Column(name = "modelo")
    @NotBlank(message = "El modelo no puede estar vacío")
    private String modelo;
    
    @Column(name = "color")
    @NotBlank(message = "El color no puede estar vacío")
    private String color;
    
    @Column(name = "puertas")
    @NotNull(message = "El número de puertas es requerido")
    @Positive(message = "El número de puertas debe ser positivo")
    private Integer puertas;
    
    // Constructor vacío (requerido por JPA)
    public Vehiculo() {}
    
    // Constructor con parámetros
    public Vehiculo(String placa, String modelo, String color, Integer puertas) {
        this.placa = placa;
        this.modelo = modelo;
        this.color = color;
        this.puertas = puertas;
    }
    
    // Getters y Setters
    public String getPlaca() {
        return placa;
    }
    
    public void setPlaca(String placa) {
        this.placa = placa;
    }
    
    public String getModelo() {
        return modelo;
    }
    
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    
    public String getColor() {
        return color;
    }
    
    public void setColor(String color) {
        this.color = color;
    }
    
    public Integer getPuertas() {
        return puertas;
    }
    
    public void setPuertas(Integer puertas) {
        this.puertas = puertas;
    }
    
    @Override
    public String toString() {
        return "Vehiculo{" +
                "placa='" + placa + '\'' +
                ", modelo='" + modelo + '\'' +
                ", color='" + color + '\'' +
                ", puertas=" + puertas +
                '}';
    }
}