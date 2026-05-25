package com.example.Entorno.servicio;

import com.example.Entorno.dominio.Empleado;
import com.example.Entorno.repositorio.EmpleadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Servicio que gestiona la lógica de negocio para los Empleados.
 */
@Service
public class EmpleadoService {

    private final EmpleadoRepository empleadoRepository;

    @Autowired
    public EmpleadoService(EmpleadoRepository empleadoRepository) {
        this.empleadoRepository = empleadoRepository;
    }

    /**
     * Obtiene todos los empleados registrados.
     */
    public List<Empleado> listarTodos() {
        return empleadoRepository.findAll();
    }

    /**
     * Busca un empleado por su ID.
     */
    public Optional<Empleado> obtenerPorId(Long id) {
        return empleadoRepository.findById(id);
    }

    /**
     * Guarda o actualiza un empleado.
     */
    public Empleado guardar(Empleado empleado) {
        return empleadoRepository.save(empleado);
    }

    /**
     * Elimina un empleado por su ID.
     */
    public void eliminar(Long id) {
        empleadoRepository.deleteById(id);
    }
}
