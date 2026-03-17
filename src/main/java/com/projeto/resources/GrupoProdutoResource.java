package com.projeto.resources;

import com.projeto.domains.dtos.GrupoProdutoDTO;
import com.projeto.services.GrupoProdutoService;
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
@RequestMapping("/api/loja/grupoProduto")
public class GrupoProdutoResource {
    private final GrupoProdutoService service;

    public GrupoProdutoResource(GrupoProdutoService service) {
        this.service = service;
    }

    // GET não paginado (simples e direto)
    @GetMapping("/all")
    public ResponseEntity<List<GrupoProdutoDTO>> listAll() {
        return ResponseEntity.ok(service.findAll());
    }

    // GET "paginado"
    @GetMapping
    public ResponseEntity<Page<GrupoProdutoDTO>> list(@PageableDefault(size = 20, sort = "descricao") Pageable pageable) {
        Page<GrupoProdutoDTO> page = service.findAll(pageable);  // Alterado para utilizar a versão paginada do serviço
        return ResponseEntity.ok(page);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GrupoProdutoDTO> findById(@PathVariable Long id) {
        GrupoProdutoDTO dto = service.findById(id);  // Corrigido para o método correto
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<GrupoProdutoDTO> create(
            @RequestBody @Validated(GrupoProdutoDTO.Create.class) GrupoProdutoDTO dto) {

        GrupoProdutoDTO created = service.create(dto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.getId())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<GrupoProdutoDTO> update(@PathVariable Long id,
                                              @RequestBody @Validated(GrupoProdutoDTO.Update.class) GrupoProdutoDTO dto) {
        dto.setId(id);
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}