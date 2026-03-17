package com.projeto.resources;

import com.projeto.domains.dtos.LojaDTO;
import com.projeto.services.LojaService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/loja/loja")
public class LojaResource {

    private final LojaService service;

    public LojaResource(LojaService service) {
        this.service = service;
    }

    @GetMapping("/all")
    public ResponseEntity<List<LojaDTO>> listAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping
    public ResponseEntity<Page<LojaDTO>> list(@PageableDefault(size = 20) Pageable pageable) {
        Page<LojaDTO> page = service.findAll(pageable);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LojaDTO> findById(@PathVariable Integer id) {
        LojaDTO dto = service.findById(id);
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<LojaDTO> create(
            @RequestBody @Validated(LojaDTO.Create.class) LojaDTO dto) {

        LojaDTO created = service.create(dto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .buildAndExpand(created.getId())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LojaDTO> update(@PathVariable Long id,
                                          @RequestBody @Validated(LojaDTO.Update.class) LojaDTO dto) {
        dto.setId(id);
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}