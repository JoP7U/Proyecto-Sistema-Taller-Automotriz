package pe.edu.taller.service;

import jakarta.transaction.Transactional;
import pe.edu.taller.dto.ClienteRequest;
import pe.edu.taller.dto.ClienteResponse;
import pe.edu.taller.entity.Cliente;
import pe.edu.taller.repository.ClienteRepository;
import pe.edu.taller.repository.VehiculoRepository;

public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final VehiculoRepository vehiculoRepository;

    public ClienteService(ClienteRepository clienteRepository, VehiculoRepository vehiculoRepository) {
        this.clienteRepository = clienteRepository;
        this.vehiculoRepository = vehiculoRepository;
    }


    @Transactional
    public ClienteResponse crear(ClienteRequest request) {
        return ClienteResponse.de(guardar(new Cliente(), request)); //FIXME: falta crear mas metodos
    }

    @Transactional
    public ClienteResponse actualizar(Long id, ClienteRequest request) {
        // Primero el 404; después las mismas reglas que al crear
        return ClienteResponse.de(guardar(buscar(id), request));
    }

    @Transactional
    public void eliminar(Long id) {
        Cliente cliente = buscar(id);
        if (vehiculoRepository.existsByClienteId(id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El cliente tiene vehículos asociados");
        }
        clienteRepository.delete(cliente);
    }


}
