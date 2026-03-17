package com.projeto.mappers;

import com.projeto.domains.GrupoProduto;
import com.projeto.domains.dtos.GrupoProdutoDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;

import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class GrupoProdutoMapper {

    private GrupoProdutoMapper() {}

    /** Converte uma Entity em DTO. */
    public static GrupoProdutoDTO toDto(GrupoProduto e) {
        if (e == null) return null;
        return new GrupoProdutoDTO(
                e.getId(),
                e.getNome()
        );
    }

    /** Cria uma nova Entity a partir do DTO (respeita id do DTO se presente). */
    public static GrupoProduto toEntity(GrupoProdutoDTO dto) {
        if (dto == null) return null;
        GrupoProduto e = new GrupoProduto();
        e.setId(dto.getId()); // se null, JPA gera; se não, usado no update
        e.setNome(dto.getNome() == null ? null : dto.getNome().trim());
        return e;
    }

    /**
     * Copia dados do DTO para uma Entity existente (PUT “completo”).
     * Não altera o id da entidade alvo.
     */
    public static void copyToEntity(GrupoProdutoDTO dto, GrupoProduto target) {
        if (dto == null || target == null) return;
        target.setNome(dto.getNome() == null ? null : dto.getNome().trim());
    }

    /** Converte uma coleção de Entities em lista de DTOs. */
    public static List<GrupoProdutoDTO> toDtoList(Collection<GrupoProduto> entities) {
        if (entities == null) return List.of();
        return entities.stream()
                .filter(Objects::nonNull)
                .map(GrupoProdutoMapper::toDto)
                .collect(Collectors.toList());
    }

    /** Converte uma coleção de DTOs em lista de Entities. */
    public static List<GrupoProduto> toEntityList(Collection<GrupoProdutoDTO> dtos) {
        if (dtos == null) return List.of();
        return dtos.stream()
                .filter(Objects::nonNull)
                .map(GrupoProdutoMapper::toEntity)
                .collect(Collectors.toList());
    }

    /** Converte Page<Entity> em Page<DTO> (preserva paginação). */
    public static Page<GrupoProdutoDTO> toDtoPage(Page<GrupoProduto> page) {
        List<GrupoProdutoDTO> content = toDtoList(page.getContent());
        return new PageImpl<>(content, page.getPageable(), page.getTotalElements());
    }

}
