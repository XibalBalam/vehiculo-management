package com.umg.vehiculo.controller.web;

import com.umg.vehiculo.entity.Vehiculo;
import com.umg.vehiculo.service.VehiculoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@RequestMapping("/vehiculos")
public class VehiculoController {
    
    @Autowired
    private VehiculoService vehiculoService;
    
    /**
     * Mostrar la página principal con el formulario y lista de vehículos
     */
    @GetMapping
    public String mostrarFormulario(Model model) {
        model.addAttribute("vehiculo", new Vehiculo());
        model.addAttribute("vehiculos", vehiculoService.obtenerTodosLosVehiculos());
        model.addAttribute("esEdicion", false);
        return "vehiculos";
    }
    
    /**
     * Procesar el formulario para agregar un nuevo vehículo
     */
    @PostMapping("/agregar")
    public String agregarVehiculo(@Valid @ModelAttribute("vehiculo") Vehiculo vehiculo,
                                 BindingResult result,
                                 Model model,
                                 RedirectAttributes redirectAttributes) {
        
        if (result.hasErrors()) {
            model.addAttribute("vehiculos", vehiculoService.obtenerTodosLosVehiculos());
            model.addAttribute("esEdicion", false);
            return "vehiculos";
        }
        
        try {
            vehiculoService.agregarVehiculo(vehiculo);
            redirectAttributes.addFlashAttribute("mensaje", "Vehículo agregado exitosamente");
            redirectAttributes.addFlashAttribute("tipoMensaje", "success");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("mensaje", e.getMessage());
            redirectAttributes.addFlashAttribute("tipoMensaje", "error");
        }
        
        return "redirect:/vehiculos";
    }
    
    /**
     * Mostrar el formulario para editar un vehículo
     */
    @GetMapping("/editar/{placa}")
    public String mostrarFormularioEdicion(@PathVariable String placa, Model model) {
        Optional<Vehiculo> vehiculo = vehiculoService.buscarPorPlaca(placa);
        
        if (vehiculo.isPresent()) {
            model.addAttribute("vehiculo", vehiculo.get());
            model.addAttribute("vehiculos", vehiculoService.obtenerTodosLosVehiculos());
            model.addAttribute("esEdicion", true);
            return "vehiculos";
        } else {
            return "redirect:/vehiculos";
        }
    }
    
    /**
     * Procesar el formulario para actualizar un vehículo
     */
    @PostMapping("/actualizar")
    public String actualizarVehiculo(@Valid @ModelAttribute("vehiculo") Vehiculo vehiculo,
                                   BindingResult result,
                                   Model model,
                                   RedirectAttributes redirectAttributes) {
        
        if (result.hasErrors()) {
            model.addAttribute("vehiculos", vehiculoService.obtenerTodosLosVehiculos());
            model.addAttribute("esEdicion", true);
            return "vehiculos";
        }
        
        try {
            vehiculoService.actualizarVehiculo(vehiculo);
            redirectAttributes.addFlashAttribute("mensaje", "Vehículo actualizado exitosamente");
            redirectAttributes.addFlashAttribute("tipoMensaje", "success");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("mensaje", e.getMessage());
            redirectAttributes.addFlashAttribute("tipoMensaje", "error");
        }
        
        return "redirect:/vehiculos";
    }
    
    /**
     * Cancelar edición y volver al formulario principal
     */
    @GetMapping("/cancelar")
    public String cancelarEdicion() {
        return "redirect:/vehiculos";
    }
}