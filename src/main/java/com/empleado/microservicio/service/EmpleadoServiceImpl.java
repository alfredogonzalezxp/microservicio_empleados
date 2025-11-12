package com.empleado.microservicio.service;

import com.empleado.microservicio.model.Empleado;
import com.empleado.microservicio.repository.EmpleadoRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmpleadoServiceImpl implements EmpleadoService {

    @Autowired
    private EmpleadoRepository empleadoRepository;

    @Override
    public List<Empleado> getAllEmpleados() {
        return empleadoRepository.findAll();
    }

    @Override
    public Optional<Empleado> getEmpleadoById(Long empleadoId) {
        if (empleadoId == null) {
            return Optional.empty();
        }
        return empleadoRepository.findById(empleadoId);
    }

    @Override
    public Empleado createEmpleado(Empleado empleado) {
        if (empleado == null) {
            throw new IllegalArgumentException("El objeto Empleado no puede ser nulo");
        }
        return empleadoRepository.save(empleado);
    }

    @Override
    public Optional<Empleado> updateEmpleado(Long empleadoId, Empleado empleadoDetails) {
        if (empleadoId == null || empleadoDetails == null) {
            return Optional.empty();
        }
        return empleadoRepository.findById(empleadoId)
                .map(empleado -> {
                    empleado.setNombre(empleadoDetails.getNombre());
                    empleado.setEmail(empleadoDetails.getEmail());
                    empleado.setDireccion(empleadoDetails.getDireccion());
                    empleado.setTelefono(empleadoDetails.getTelefono());
                    return empleadoRepository.save(empleado);
                });
    }

    @Override
    public boolean deleteEmpleado(Long empleadoId) {
        if (empleadoId == null) {
            return false;
        }
        if (empleadoRepository.existsById(empleadoId)) {
            empleadoRepository.deleteById(empleadoId);
            return true;
        }
        return false;
    }
}
