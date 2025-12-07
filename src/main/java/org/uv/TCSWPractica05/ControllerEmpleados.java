package org.uv.TCSWPractica05;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 *
 * @author josue
 */
@RestController
@RequestMapping("/empleados")
public class ControllerEmpleados {

    @Autowired
    private RepositoryEmpleados repositoryEmpleados;

    @GetMapping()
    public List<Empleados> list() {
        return repositoryEmpleados.findAll();
    }

    @GetMapping("/{id}")
    public Object get(@PathVariable Long id) {
        Optional<Empleados> emp = repositoryEmpleados.findById(id);
        if (!emp.isEmpty()) {
            return emp.get();
        } else {
            return null;
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Empleados> put(@PathVariable Long id, @RequestBody Empleados empActualizado) {
        Optional<Empleados> empleadoExistenteOptional = repositoryEmpleados.findById(id);

        if (empleadoExistenteOptional.isPresent()) {
            Empleados empleadoExistente = empleadoExistenteOptional.get();

            empleadoExistente.setNombre(empActualizado.getNombre());
            empleadoExistente.setDireccion(empActualizado.getDireccion());
            empleadoExistente.setTelefono(empActualizado.getTelefono()); // <-- Esta es la nueva

            Empleados empleadoGuardado = repositoryEmpleados.save(empleadoExistente);

            return ResponseEntity.ok(empleadoGuardado);
        } else {
            return ResponseEntity.noContent().build();
        }
    }

    @PostMapping
    public ResponseEntity<Empleados> post(@RequestBody Empleados emp) {
        Empleados empNew = repositoryEmpleados.save(emp);
        return ResponseEntity.ok(empNew);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        if (repositoryEmpleados.existsById(id)) {
            repositoryEmpleados.deleteById(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.noContent().build();
        }
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(value = HttpStatus.INTERNAL_SERVER_ERROR, reason = "Error message")
    public void handleError() {
    }

}
