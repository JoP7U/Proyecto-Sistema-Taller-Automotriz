//datos de salida
package pe.edu.taller.dto;

import pe.edu.taller.entity.Cliente;

public record ClienteResponse(
        Long id,
        String tipoDocumento,
        String numeroDocumento,
        String nombres,
        String telefono,
        String correo,
        String direccion
) {
    public static ClienteResponse de(Cliente cliente){
        return new ClienteResponse(
                cliente.getId(),
                cliente.getTipoDocumento().name(),
                cliente.getNumeroDocumento(),
                cliente.getNombres(),
                cliente.getTelefono(),
                cliente.getCorreo(),
                cliente.getDireccion());
    }
}
