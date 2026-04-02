/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaparqueadero.demo.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import sistemaparqueadero.demo.entity.Vehiculo;
import sistemaparqueadero.demo.repository.Vehiculorepository;

@RestController
@RequestMapping("/vehiculos")
public class VehiculoController {

    @Autowired
    private Vehiculorepository vehiculorepository;

    // Listar todos los vehículos
    @GetMapping
    public List<Vehiculo> listarVehiculos(){
        return vehiculorepository.findAll();
    }

    // Guardar vehículo
    @PostMapping
    public Vehiculo guardarVehiculo(@RequestBody Vehiculo vehiculo){
        return vehiculorepository.save(vehiculo);
    }

    // Buscar vehículo por id
    @GetMapping("/{id}")
    public Vehiculo buscarVehiculo(@PathVariable Long id){
        return vehiculorepository.findById(id).orElse(null);
    }

    // Eliminar vehículo
    @DeleteMapping("/{id}")
    public void eliminarVehiculo(@PathVariable Long id){
        vehiculorepository.deleteById(id);
    }

}