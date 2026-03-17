package com.projeto.resources;

import com.projeto.domains.dtos.VendedorDTO;
import com.projeto.services.VendedorService;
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
@RequestMapping("/api/loja/vendedor")
public class VendedorResource {
    private final VendedorService service;

    public VendedorResource(VendedorService service) {
        this.service = service;
    }

    // GET não paginado (simples e direto)
    @GetMapping("/all")
    public ResponseEntity<List<VendedorDTO>> listAll() {
        return ResponseEntity.ok(service.findAll());
    }

    // GET "paginado"
    @GetMapping
    public ResponseEntity<Page<VendedorDTO>> list(@PageableDefault(size = 20, sort = "descricao") Pageable pageable) {
        Page<VendedorDTO> page = service.findAll(pageable);  // Alterado para utilizar a versão paginada do serviço
        return ResponseEntity.ok(page);
    }

    @GetMapping("/{id}")
    public ResponseEntity<VendedorDTO> findById(@PathVariable Long id) {
        VendedorDTO dto = service.findById(id);  // Corrigido para o método correto
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<VendedorDTO> create(
            @RequestBody @Validated(VendedorDTO.Create.class) VendedorDTO dto) {

        VendedorDTO created = service.create(dto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.getId())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<VendedorDTO> update(@PathVariable Long id,
                                             @RequestBody @Validated(VendedorDTO.Update.class) VendedorDTO dto) {
        dto.setId(id);
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}