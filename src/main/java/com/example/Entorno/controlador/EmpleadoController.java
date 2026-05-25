package com.example.Entorno.controlador;

import com.example.Entorno.dominio.Empleado;
import com.example.Entorno.servicio.EmpleadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para gestionar las peticiones relacionadas con los
 * Empleados.
 */
@RestController
@RequestMapping("/empleados")
public class EmpleadoController {

    private final EmpleadoService empleadoService;

    @Autowired
    public EmpleadoController(EmpleadoService empleadoService) {
        this.empleadoService = empleadoService;
    }

    /**
     * Endpoint para listar todos los empleados.
     * GET /empleados
     */
    @GetMapping
    public List<Empleado> listarTodos() {
        return empleadoService.listarTodos();
    }

    /**
     * Endpoint para obtener un empleado por su ID.
     * GET /empleados/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Empleado> obtenerPorId(@PathVariable Long id) {
        return empleadoService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Endpoint para crear un nuevo empleado.
     * POST /empleados
     */
    @PostMapping
    public Empleado crear(@RequestBody Empleado empleado) {
        return empleadoService.guardar(empleado);
    }

    /**
     * Endpoint para actualizar un empleado existente.
     * PUT /empleados/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Empleado> actualizar(@PathVariable Long id, @RequestBody Empleado empleadoDetalles) {
        return empleadoService.obtenerPorId(id)
                .map(empleadoExistente -> {
                    empleadoExistente.setNombre(empleadoDetalles.getNombre());
                    empleadoExistente.setEmail(empleadoDetalles.getEmail());
                    empleadoExistente.setSalario(empleadoDetalles.getSalario());
                    Empleado actualizado = empleadoService.guardar(empleadoExistente);
                    return ResponseEntity.ok(actualizado);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Endpoint para eliminar un empleado por su ID.
     * DELETE /empleados/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (empleadoService.obtenerPorId(id).isPresent()) {
            empleadoService.eliminar(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
