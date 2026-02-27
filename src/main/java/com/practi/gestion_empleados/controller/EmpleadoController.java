package com.practi.gestion_empleados.controller;

import com.practi.gestion_empleados.model.Empleado;
import com.practi.gestion_empleados.repository.EmpleadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/empleados")
@CrossOrigin(origins = "*") 
public class EmpleadoController {

    @Autowired
    private EmpleadoRepository repository;

    @GetMapping
    public List<Empleado> listar() {
        // Orden descendente por fecha
        return repository.findAllByOrderByFechaIngresoDesc();
    }

    @PostMapping
    public Empleado guardar(@RequestBody Empleado empleado) {
        return repository.save(empleado);
    }

    @PutMapping("/{id}")
    public Empleado actualizar(@PathVariable Long id, @RequestBody Empleado datos) {
        return repository.findById(id).map(e -> {
            e.setNombreCompleto(datos.getNombreCompleto());
            e.setCargo(datos.getCargo());
            e.setEmail(datos.getEmail());
            e.setFechaIngreso(datos.getFechaIngreso());
            return repository.save(e);
        }).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}