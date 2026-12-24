package pe.edu.taller.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.taller.entity.Usuario;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // POST /api/auth/login
    Optional<Usuario> findByCorreo(String correo);

    // POST /api/usuarios: correo único (409)
    boolean existsByCorreo(String correo);

    // GET /api/usuarios/mecanicos: usuarios activos con el rol indicado
    List<Usuario> findByRolNombreAndActivoTrueOrderByNombre(String rolNombre);

    // POST y PUT /api/ordenes: valida de una vez que el mecanico exista, estw activo y tenga el rol indicado
    Optional<Usuario> findByIdAndRolNombreAndActivoTrue(Long id, String rolNombre);
}
