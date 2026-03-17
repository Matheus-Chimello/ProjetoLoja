package com.projeto.resources;

import com.projeto.domains.dtos.ClienteDTO;
import com.projeto.services.ClienteService;
import jakarta.validation.ConstraintViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@Validated
@RestController
@RequestMapping("/api/loja/cliente")
public class ClienteResource {
    private final ClienteService service;

    public ClienteResource(ClienteService service) {
        this.service = service;
    }

    // GET não paginado (simples e direto)
    @GetMapping("/all")
    public ResponseEntity<List<ClienteDTO>> listAll() {
        return ResponseEntity.ok(service.findAll());
    }

    // GET "paginado"
    @GetMapping
    public ResponseEntity<Page<ClienteDTO>> list(@PageableDefault(size = 20, sort = "descricao") Pageable pageable) {
        Page<ClienteDTO> page = service.findAll(pageable);  // Alterado para utilizar a versão paginada do serviço
        return ResponseEntity.ok(page);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteDTO> findById(@PathVariable Long id) {
        ClienteDTO dto = service.findById(id);  // Corrigido para o método correto
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<ClienteDTO> create(@RequestBody @Validated(ClienteDTO.Create.class) ClienteDTO dto) {
        // Validação explícita do email
        if (dto.getEmail() == null || dto.getEmail().isBlank()) {
            return ResponseEntity.badRequest().body(null);
        }
        try {
            ClienteDTO created = service.create(dto);
            URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                    .path("/{id}")
                    .buildAndExpand(created.getId())
                    .toUri();
            return ResponseEntity.created(location).body(created);
        } catch (ConstraintViolationException e) {
            // Retorna 400 Bad Request caso haja erro de validação
            return ResponseEntity.badRequest().body(null);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteDTO> update(@PathVariable Long id,
                                             @RequestBody @Validated(ClienteDTO.Update.class) ClienteDTO dto) {
        dto.setId(id);
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}