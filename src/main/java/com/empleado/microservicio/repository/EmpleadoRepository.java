package com.empleado.microservicio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.empleado.microservicio.model.Empleado;

@Repository
public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {
}

/*
Summary

By writing just this simple interface, you have instructed
the Spring Framework to generate all the necessary code to:
Connect to the database.
Create, read, update, and delete records in the empleados
table.
Map the data from the table rows into your Empleado Java
objects and vice-versa.
This saves you from writing a lot of repetitive 
"boilerplate" code for data access, allowing you to focus on
your application's business logic in the service layer. 

 
*/