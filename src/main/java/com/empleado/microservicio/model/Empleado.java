package com.empleado.microservicio.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "empleados")
public class Empleado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre", length = 100)
    private String nombre;

    @Column(name = "email", length = 255)
    private String email;

    @Column(name = "direccion", length = 255)
    private String direccion;

    @Column(name = "telefono", length = 100)
    private String telefono;

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
}

/*
 From the Web to your Controller: When you send a JSON
  request to create a new employee, Spring uses this
   blueprint to automatically convert your JSON data 
   into an Empleado object. 

   In short, Empleado.java is the central data model for
    an employee. It acts as a data container that connects
     your web requests, your business logic, and your database table together.
  
  
 
*/