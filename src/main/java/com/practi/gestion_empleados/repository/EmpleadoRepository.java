package com.practi.gestion_empleados.repository;

import com.practi.gestion_empleados.model.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

//  'interface' para que Spring Data JPA maneje la conexión segura 
public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {
    
    // "Tabla ordenada por fecha de ingreso (descendente)" 
    List<Empleado> findAllByOrderByFechaIngresoDesc();
}