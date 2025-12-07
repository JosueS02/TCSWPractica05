package org.uv.TCSWPractica05;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author josue
 */
public interface RepositoryEmpleados extends JpaRepository<Empleados, Long> {
    
}
