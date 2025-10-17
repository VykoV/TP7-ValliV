package apiRest.TP7_ValliV.service;

import apiRest.TP7_ValliV.exception.RecursoNoEncontradoException;
import apiRest.TP7_ValliV.model.Empleado;
import apiRest.TP7_ValliV.repository.EmpleadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpleadoService {

    //Constructor
    @Autowired
    private final EmpleadoRepository empleadoRepository;

    public EmpleadoService(EmpleadoRepository empleadoRepository){
        this.empleadoRepository = empleadoRepository;
    }

    //Metodos
    public Empleado obtenerEmpleadoId(int id) {
        return empleadoRepository.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Empleado no encontrado"));
    }

    public List<Empleado> obtenerEmpleados() {
        return empleadoRepository.findAll();
    }
    public Empleado guardarEmpleado(Empleado empleado) throws Exception {
        if(empleado.getCargo() == null || empleado.getCargo().trim().isEmpty() ){
           throw new IllegalAccessException("El cargo del empleado es obligatorio");
        }
          return  empleadoRepository.save(empleado);

    }
    public Empleado actualizarEmpleado(int id ,Empleado empleado) {
        Empleado emp = obtenerEmpleadoId(id);
        emp.setApellido(empleado.getApellido());
        emp.setNombre(empleado.getNombre());
        emp.setCargo(empleado.getCargo());
        emp.setTratamiento(empleado.getTratamiento());
        emp.setFecha_nacimiento(empleado.getFecha_nacimiento());
        emp.setFecha_contratacion(empleado.getFecha_contratacion());
        emp.setDireccion(empleado.getDireccion());
        emp.setTelefono_domicilio(empleado.getTelefono_domicilio());
        emp.setNotas(empleado.getNotas());
        emp.setJefe(empleado.getJefe());
        return empleadoRepository.save(emp);
    }
    public void eliminarEmpleadoID(int id) {
        empleadoRepository.deleteById(id);
    }

    public List<Empleado> buscarCargo(String cargo){
        return empleadoRepository.findByCargo(cargo);
    }

}
