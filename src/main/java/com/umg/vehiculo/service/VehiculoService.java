package com.umg.vehiculo.service;

import com.umg.vehiculo.entity.Vehiculo;
import com.umg.vehiculo.repository.VehiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VehiculoService {
    
    @Autowired
    private VehiculoRepository vehiculoRepository;
    
    /**
     * Método para agregar un nuevo vehículo
     * @param vehiculo El vehículo a agregar
     * @return El vehículo guardado
     * @throws RuntimeException Si ya existe un vehículo con esa placa
     */
    public Vehiculo agregarVehiculo(Vehiculo vehiculo) {
        // Verificar si ya existe un vehículo con esa placa
        if (vehiculoRepository.existsById(vehiculo.getPlaca())) {
            throw new RuntimeException("Ya existe un vehículo con la placa: " + vehiculo.getPlaca());
        }
        return vehiculoRepository.save(vehiculo);
    }
    
    /**
     * Método para actualizar un vehículo existente
     * @param vehiculo El vehículo con los datos actualizados
     * @return El vehículo actualizado
     * @throws RuntimeException Si no existe un vehículo con esa placa
     */
    public Vehiculo actualizarVehiculo(Vehiculo vehiculo) {
        // Verificar si existe el vehículo con esa placa
        if (!vehiculoRepository.existsById(vehiculo.getPlaca())) {
            throw new RuntimeException("No existe un vehículo con la placa: " + vehiculo.getPlaca());
        }
        return vehiculoRepository.save(vehiculo);
    }
    
    /**
     * Método para buscar un vehículo por placa
     * @param placa La placa del vehículo a buscar
     * @return Optional con el vehículo si existe
     */
    public Optional<Vehiculo> buscarPorPlaca(String placa) {
        return vehiculoRepository.findById(placa);
    }
    
    /**
     * Método para obtener todos los vehículos
     * @return Lista de todos los vehículos
     */
    public List<Vehiculo> obtenerTodosLosVehiculos() {
        return vehiculoRepository.findAll();
    }
    
    /**
     * Método para verificar si existe un vehículo con una placa específica
     * @param placa La placa a verificar
     * @return true si existe, false si no existe
     */
    public boolean existeVehiculo(String placa) {
        return vehiculoRepository.existsById(placa);
    }
}