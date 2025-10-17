package apiRest.TP7_ValliV.controller;

import apiRest.TP7_ValliV.model.Empleado;
import apiRest.TP7_ValliV.service.EmpleadoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/empleados")
public class EmpleadoController {

    private final EmpleadoService empleadoService;

    public EmpleadoController(EmpleadoService empleadoService) {
        this.empleadoService = empleadoService;
    }

    @GetMapping
    public ResponseEntity<?> obtenerTodos() {
        try {
            return ResponseEntity.ok(empleadoService.obtenerEmpleados());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al listar empleados: " + e.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<?> guardarEmpleado(@RequestBody Empleado empleado) {
        try {
            Empleado nuevo = empleadoService.guardarEmpleado(empleado);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Ocurrió un error al crear el empleado: " + e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable int id) {
        try {
            Empleado emp = empleadoService.obtenerEmpleadoId(id);
            return ResponseEntity.status(HttpStatus.CREATED).body(emp);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Ocurrió un error al obtener el empleado: " + e.getMessage());
        }
    }

    @PostMapping("/cargo")
    public ResponseEntity<?> buscarCargo(@RequestParam("valor") String cargo) {
        try {
            return ResponseEntity.ok(empleadoService.buscarCargo(cargo));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Ocurrió un error al buscar el empleado: " + e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarEmpleado(@PathVariable int id, @RequestBody Empleado emp) {
        try {
            Empleado actualizado = empleadoService.actualizarEmpleado(id, emp);
            return ResponseEntity.status(HttpStatus.CREATED).body(actualizado);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Ocurrió un error al actualizar el empleado: " + e.getMessage());
        }

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarEmpleado(@PathVariable int id) {
        try {
            empleadoService.eliminarEmpleadoID(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Ocurrió un error al eliminar el empleado: " + e.getMessage());
        }
    }
}
