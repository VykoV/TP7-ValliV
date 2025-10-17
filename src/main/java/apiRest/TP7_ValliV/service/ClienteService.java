package apiRest.TP7_ValliV.service;

import apiRest.TP7_ValliV.exception.RecursoNoEncontradoException;
import apiRest.TP7_ValliV.model.Cliente;
import apiRest.TP7_ValliV.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {
    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository){
        this.clienteRepository = clienteRepository;
    }

    //Metodos
    public Cliente obtenerPorId(String id) {
        return clienteRepository.findById(id) .orElseThrow(() -> new RecursoNoEncontradoException("Cliente no encontrado"));
    }

    public List<Cliente> obtenerTodos() {
        return clienteRepository.findAll();
    }
    public Cliente guardarCliente(Cliente cliente) {
       return clienteRepository.save(cliente);
    }
    public Cliente actualizarCliente(String id ,Cliente cliente) {
        Cliente cli = obtenerPorId(id);
        cli.setNombre_empresa(cliente.getNombre_empresa());
        cli.setNombre_contrato(cliente.getNombre_contrato());
        cli.setCargo_contacto(cliente.getCargo_contacto());
        cli.setDireccion(cliente.getDireccion());
        cli.setTelefono(cliente.getTelefono());
        cli.setFax(cliente.getFax());
        cli.setFecha_alta(cliente.getFecha_alta());
        return clienteRepository.save(cli);
    }
    public void eliminarClientePorId(String id) {
        if (!clienteRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("Cliente no encontrado");
        } else {
            clienteRepository.deleteById(id);
        }
    }
}
