package com.projeto.resources;

import com.projeto.domains.dtos.ProdutoDTO;
import com.projeto.services.ProdutoService;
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
@RequestMapping("/api/loja/produto")
public class ProdutoResource {
    private final ProdutoService service;

    public ProdutoResource(ProdutoService service) {
        this.service = service;
    }

    // GET não paginado (simples e direto)
    @GetMapping("/all")
    public ResponseEntity<List<ProdutoDTO>> listAll() {
        return ResponseEntity.ok(service.findAll());
    }

    // GET "paginado"
    @GetMapping
    public ResponseEntity<Page<ProdutoDTO>> list(@PageableDefault(size = 20, sort = "descricao") Pageable pageable) {
        Page<ProdutoDTO> page = service.findAll(pageable);  // Alterado para utilizar a versão paginada do serviço
        return ResponseEntity.ok(page);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProdutoDTO> findById(@PathVariable Long id) {
        ProdutoDTO dto = service.findById(id);  // Corrigido para o método correto
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<ProdutoDTO> create(
            @RequestBody @Validated(ProdutoDTO.Create.class) ProdutoDTO dto) {

        ProdutoDTO created = service.create(dto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.getId())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProdutoDTO> update(@PathVariable Long id,
                                             @RequestBody @Validated(ProdutoDTO.Update.class) ProdutoDTO dto) {
        dto.setId(id);
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}