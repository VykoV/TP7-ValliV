package apiRest.TP7_ValliV.repository;

import apiRest.TP7_ValliV.model.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface EmpleadoRepository extends JpaRepository<Empleado, Integer> {

    //Metodo Personalizado
    List<Empleado> findByCargo(String cargo);

}
