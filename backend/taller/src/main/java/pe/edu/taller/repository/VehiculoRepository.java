package pe.edu.taller.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.taller.entity.Vehiculo;

public interface VehiculoRepository extends JpaRepository<Vehiculo, Long> {

    boolean existsByClienteId(Long clienteId);
}
