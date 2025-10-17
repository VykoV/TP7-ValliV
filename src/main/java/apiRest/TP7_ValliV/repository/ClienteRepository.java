package apiRest.TP7_ValliV.repository;

import apiRest.TP7_ValliV.model.Cliente;
import apiRest.TP7_ValliV.model.Empleado;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface ClienteRepository extends JpaRepository<Cliente, String> {


}
