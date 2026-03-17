package com.projeto.resources;

import com.projeto.domains.dtos.MarcaDTO;
import com.projeto.services.MarcaService;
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
@RequestMapping("/api/loja/marca")
public class MarcaResource {
    private final MarcaService service;

    public MarcaResource(MarcaService service) {
        this.service = service;
    }

    // GET não paginado (simples e direto)
    @GetMapping("/all")
    public ResponseEntity<List<MarcaDTO>> listAll() {
        return ResponseEntity.ok(service.findAll());
    }

    // GET "paginado"
    @GetMapping
    public ResponseEntity<Page<MarcaDTO>> list(@PageableDefault(size = 20, sort = "descricao") Pageable pageable) {
        Page<MarcaDTO> page = service.findAll(pageable);  // Alterado para utilizar a versão paginada do serviço
        return ResponseEntity.ok(page);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MarcaDTO> findById(@PathVariable Long id) {
        MarcaDTO dto = service.findById(id);  // Corrigido para o método correto
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<MarcaDTO> create(
            @RequestBody @Validated(MarcaDTO.Create.class) MarcaDTO dto) {

        MarcaDTO created = service.create(dto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.getId())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MarcaDTO> update(@PathVariable Long id,
                                                  @RequestBody @Validated(MarcaDTO.Update.class) MarcaDTO dto) {
        dto.setId(id);
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}