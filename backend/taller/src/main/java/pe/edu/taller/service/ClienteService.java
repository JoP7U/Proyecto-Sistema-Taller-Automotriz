package pe.edu.taller.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import pe.edu.taller.dto.ClienteRequest;
import pe.edu.taller.dto.ClienteResponse;
import pe.edu.taller.entity.Cliente;
import pe.edu.taller.enums.TipoDocumento;
import pe.edu.taller.repository.ClienteRepository;
import pe.edu.taller.repository.VehiculoRepository;

import java.util.Arrays;
import java.util.Locale;
import java.util.stream.Collectors;

public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final VehiculoRepository vehiculoRepository;

    public ClienteService(ClienteRepository clienteRepository, VehiculoRepository vehiculoRepository) {
        this.clienteRepository = clienteRepository;
        this.vehiculoRepository = vehiculoRepository;
    }

    @Transactional(readOnly = true)
    public Page<ClienteResponse> listar(String buscar, Pageable pageable){
        String texto = buscar == null ? "": buscar.trim();
        return clienteRepository.findByNombresContainingIgnoreCaseOrNumeroDocumentoContaining(texto, texto, pageable).map(ClienteResponse::de);
    }

    @Transactional
    public ClienteResponse obtener(Long id){
        return ClienteResponse.de(buscar(id));
    }

    @Transactional
    public ClienteResponse crear(ClienteRequest request) {
        return ClienteResponse.de(guardar(new Cliente(), request));
    }

    @Transactional
    public ClienteResponse actualizar(Long id, ClienteRequest request) {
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

    //-----//
    private Cliente buscar(Long id){
        return clienteRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente no encontrado")
        );
    }

    private Cliente guardar(Cliente cliente, ClienteRequest request) {
        TipoDocumento tipo = convertirTipo(request.tipoDocumento());
        String numero = request.numeroDocumento().trim();
        validarFormato(tipo, numero);

        boolean repetido = cliente.getId() == null
                ? clienteRepository.existsByNumeroDocumento(numero)
                : clienteRepository.existsByNumeroDocumentoAndIdNot(numero, cliente.getId());
        if (repetido) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe un cliente con ese número de documento");
        }

        cliente.setTipoDocumento(tipo);
        cliente.setNumeroDocumento(numero);
        cliente.setNombres(request.nombres().trim());
        cliente.setTelefono(opcional(request.telefono()));
        cliente.setCorreo(opcional(request.correo()));
        cliente.setDireccion(opcional(request.direccion()));
        return clienteRepository.save(cliente);
    }

    private TipoDocumento convertirTipo(String texto) {
        try {
            return TipoDocumento.valueOf(texto.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            String permitidos = Arrays.stream(TipoDocumento.values())
                    .map(Enum::name)
                    .collect(Collectors.joining(", "));
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Tipo de documento inválido. Valores permitidos: " + permitidos);
        }
    }

    // CE y PASAPORTE no tienen longitud fija: solo aplica el máximo de 15 que ya valida el DTO
    private void validarFormato(TipoDocumento tipo, String numero) {
        if (tipo == TipoDocumento.DNI && !numero.matches("\\d{8}")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El DNI debe tener 8 dígitos");
        }
        if (tipo == TipoDocumento.RUC && !numero.matches("\\d{11}")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El RUC debe tener 11 dígitos");
        }
    }

    // filtro: si llega vacío se guarda como null
    private String opcional(String texto) {
        return texto == null || texto.isBlank() ? null : texto.trim();
    }


}
