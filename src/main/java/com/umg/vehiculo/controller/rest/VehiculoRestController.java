package com.umg.vehiculo.controller.rest;

import com.umg.vehiculo.entity.Vehiculo;
import com.umg.vehiculo.service.VehiculoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/vehiculos")
@CrossOrigin(origins = "*") // Permitir CORS para pruebas
public class VehiculoRestController {
    
    @Autowired
    private VehiculoService vehiculoService;
    
    /**
     * Endpoint para agregar un nuevo vehículo
     * POST /api/vehiculos
     */
    @PostMapping
    public ResponseEntity<?> agregarVehiculo(@Valid @RequestBody Vehiculo vehiculo) {
        try {
            Vehiculo vehiculoGuardado = vehiculoService.agregarVehiculo(vehiculo);
            return ResponseEntity.status(HttpStatus.CREATED).body(vehiculoGuardado);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("{\"error\": \"" + e.getMessage() + "\"}");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("{\"error\": \"Error interno del servidor\"}");
        }
    }
    
    /**
     * Endpoint para actualizar un vehículo existente
     * PUT /api/vehiculos/{placa}
     */
    @PutMapping("/{placa}")
    public ResponseEntity<?> actualizarVehiculo(@PathVariable String placa, 
                                               @Valid @RequestBody Vehiculo vehiculo) {
        try {
            // Asegurar que la placa del path coincida con la del body
            vehiculo.setPlaca(placa);
            Vehiculo vehiculoActualizado = vehiculoService.actualizarVehiculo(vehiculo);
            return ResponseEntity.ok(vehiculoActualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("{\"error\": \"" + e.getMessage() + "\"}");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("{\"error\": \"Error interno del servidor\"}");
        }
    }
    
    /**
     * Endpoint para obtener un vehículo por placa
     * GET /api/vehiculos/{placa}
     */
    @GetMapping("/{placa}")
    public ResponseEntity<?> obtenerVehiculo(@PathVariable String placa) {
        Optional<Vehiculo> vehiculo = vehiculoService.buscarPorPlaca(placa);
        if (vehiculo.isPresent()) {
            return ResponseEntity.ok(vehiculo.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("{\"error\": \"Vehículo no encontrado con placa: " + placa + "\"}");
        }
    }
    
    /**
     * Endpoint para obtener todos los vehículos
     * GET /api/vehiculos
     */
    @GetMapping
    public ResponseEntity<List<Vehiculo>> obtenerTodosLosVehiculos() {
        List<Vehiculo> vehiculos = vehiculoService.obtenerTodosLosVehiculos();
        return ResponseEntity.ok(vehiculos);
    }
}