package apiRest.TP7_ValliV.controller;

import apiRest.TP7_ValliV.model.Cliente;
import apiRest.TP7_ValliV.service.ClienteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final ClienteService clienteService;
    public ClienteController(ClienteService clienteService) { this.clienteService = clienteService; }

    @GetMapping
    public ResponseEntity<?> obtenerTodos() {
        try {
            List<Cliente> lista = clienteService.obtenerTodos();
            return ResponseEntity.ok(lista);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al listar clientes: " + e.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<?> guardarCliente( @RequestBody Cliente cliente) {
        try {
            Cliente nuevo = clienteService.guardarCliente(cliente);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al crear cliente: " + e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarCliente(@PathVariable String id, @RequestBody Cliente datos) {
        try {
            Cliente actualizado = clienteService.actualizarCliente(id, datos);
            return ResponseEntity.ok(actualizado);
        }  catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al actualizar cliente: " + e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarClientePorId(@PathVariable String id) {
        try {
            clienteService.eliminarClientePorId(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al eliminar cliente: " + e.getMessage());
        }
    }
}
