package com.empleado.microservicio.service;

import java.util.List;
import java.util.Optional;

import com.empleado.microservicio.model.Empleado;

public interface EmpleadoService {
    List<Empleado> getAllEmpleados();
    Optional<Empleado> getEmpleadoById(Long empleadoId);
    Empleado createEmpleado(Empleado empleado);
    Optional<Empleado> updateEmpleado(Long empleadoId, Empleado empleadoDetails);
    boolean deleteEmpleado(Long empleadoId);
}


/*
List<Empleado> getAllEmpleados();

"Get me a list of all employees."
Optional<Empleado> getEmpleadoById(Long empleadoId);

"Find one employee using their ID." (It's Optional because
 the employee might not exist).
Empleado createEmpleado(Empleado empleado);

"Create a new employee."
Optional<Empleado> updateEmpleado(Long empleadoId, 
Empleado empleadoDetails);

"Update an existing employee's information." 
(It's Optional because the employee you want to update might not exist).
boolean deleteEmpleado(Long empleadoId);

"Delete an employee using their ID." (Returns true if it
 worked, false if it failed).
In short, this file is a contract that says: 
"Any class that wants to be an 'Employee Service' 
must know how to perform these five specific actions."

The actual work is done in another file, EmpleadoServiceImpl,
which follows this contract.

*/ 