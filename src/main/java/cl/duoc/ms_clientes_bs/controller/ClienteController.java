package cl.duoc.ms_clientes_bs.controller;

import cl.duoc.ms_clientes_bs.model.dto.ClienteDTO;
import cl.duoc.ms_clientes_bs.service.ClienteService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;



import java.util.List;

@RestController
@RequestMapping("/api/v1/clientes")
@Slf4j
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping
    public ResponseEntity<List<ClienteDTO>> listar() {
        log.info("BS - GET /api/v1/clientes");
        return ResponseEntity.ok(clienteService.listarClientes());
    }

    @PostMapping
    public ResponseEntity<ClienteDTO> crear(@Valid @RequestBody ClienteDTO clienteDTO) {
        log.info("BS - POST /api/v1/clientes, datos: {}", clienteDTO);
        ClienteDTO creado = clienteService.crearCliente(clienteDTO);
        log.info("BS - respuesta: {}", creado);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    //Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<ClienteDTO> obtenerPorId(@PathVariable Long id) {
        log.info("BS - GET /api/v1/clientes/{}", id);
        return ResponseEntity.ok(clienteService.obtenerClientePorId(id));
    }

    //Actualizar
    @PutMapping("/{id}")
    public ResponseEntity<ClienteDTO> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody ClienteDTO clienteDTO) {
        log.info("BS - PUT /api/v1/clientes/{}", id);
        clienteDTO.setId(id);
        return ResponseEntity.ok(clienteService.actualizarCliente(id, clienteDTO));
    }

    //Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        log.info("BS - DELETE /api/v1/clientes/{}", id);
        clienteService.eliminarCliente(id);
        return ResponseEntity.noContent().build();
    }
}