package com.umg.vehiculo.repository;

import com.umg.vehiculo.entity.Vehiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VehiculoRepository extends JpaRepository<Vehiculo, String> {
    // JpaRepository ya proporciona métodos básicos como save(), findById(), findAll(), delete(), etc.
    // La clave primaria es String porque usamos la placa como ID
}