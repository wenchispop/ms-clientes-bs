package cl.duoc.ms_clientes_bs.service;

import cl.duoc.ms_clientes_bs.client.ClienteDbFeignClient;
import cl.duoc.ms_clientes_bs.model.dto.ClienteDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@Slf4j
public class ClienteService {

    private final ClienteDbFeignClient clienteDbFeignClient;

    public ClienteService(ClienteDbFeignClient clienteDbFeignClient) {
        this.clienteDbFeignClient = clienteDbFeignClient;
    }

    //Listar
    public List<ClienteDTO> listarClientes() {
        log.info("BS - solicitando lista de clientes al DB");
        return clienteDbFeignClient.listarClientes();
    }

    //Crear
    public ClienteDTO crearCliente(ClienteDTO clienteDTO) {
        log.info("BS - enviando cliente al DB para creación: {}", clienteDTO);
        return clienteDbFeignClient.crearCliente(clienteDTO);
    }

    // Obtener por ID
    public ClienteDTO obtenerClientePorId(Long id) {
        log.info("BS - solicitando cliente {} al DB", id);
        return clienteDbFeignClient.obtenerClientePorId(id);
    }

    //Actualizar
    public ClienteDTO actualizarCliente(Long id, ClienteDTO clienteDTO) {
        log.info("BS - enviando actualización de cliente {} al DB", id);
        return clienteDbFeignClient.actualizarCliente(id, clienteDTO);
    }

    //Eliminar
    public void eliminarCliente(Long id) {
        log.info("BS - eliminando cliente {} en DB", id);
        clienteDbFeignClient.eliminarCliente(id);
    }
}