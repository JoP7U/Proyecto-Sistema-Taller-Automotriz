package pe.edu.taller.repository;


import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.taller.entity.Cliente;

import java.awt.print.Pageable;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    //documento unico
    boolean existsByNumeroDocumento(String numeroDocumento);

    boolean existsByNumeroDocumentoAndIdNot(String numeroDocumento, Long id);

    Page<Cliente> findByNombresContainingIgnoreCaseOrNumeroDocumentoContaining(
            String nombres, String numeroDocumento, Pageable pageable);

}
