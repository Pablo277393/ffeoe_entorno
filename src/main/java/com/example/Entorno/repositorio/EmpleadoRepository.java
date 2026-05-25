package com.example.Entorno.repositorio;

import com.example.Entorno.dominio.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio JPA para la entidad Empleado.
 * Proporciona métodos para operaciones de base de datos.
 */
@Repository
public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {
}
