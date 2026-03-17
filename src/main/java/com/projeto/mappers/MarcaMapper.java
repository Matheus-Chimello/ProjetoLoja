package com.projeto.mappers;

import com.projeto.domains.Marca;
import com.projeto.domains.dtos.MarcaDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;

import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class MarcaMapper {

    private MarcaMapper() {}

    /** Converte uma Entity em DTO. */
    public static MarcaDTO toDto(Marca e) {
        if (e == null) return null;
        return new MarcaDTO(
                e.getId(),
                e.getNome()
        );
    }

    /** Cria uma nova Entity a partir do DTO (respeita id do DTO se presente). */
    public static Marca toEntity(MarcaDTO dto) {
        if (dto == null) return null;
        Marca e = new Marca();
        e.setId(dto.getId()); // se null, JPA gera; se não, usado no update
        e.setNome(dto.getNome() == null ? null : dto.getNome().trim());
        return e;
    }

    /**
     * Copia dados do DTO para uma Entity existente (PUT “completo”).
     * Não altera o id da entidade alvo.
     */
    public static void copyToEntity(MarcaDTO dto, Marca target) {
        if (dto == null || target == null) return;
        target.setNome(dto.getNome() == null ? null : dto.getNome().trim());
    }

    /** Converte uma coleção de Entities em lista de DTOs. */
    public static List<MarcaDTO> toDtoList(Collection<Marca> entities) {
        if (entities == null) return List.of();
        return entities.stream()
                .filter(Objects::nonNull)
                .map(MarcaMapper::toDto)
                .collect(Collectors.toList());
    }

    /** Converte uma coleção de DTOs em lista de Entities. */
    public static List<Marca> toEntityList(Collection<MarcaDTO> dtos) {
        if (dtos == null) return List.of();
        return dtos.stream()
                .filter(Objects::nonNull)
                .map(MarcaMapper::toEntity)
                .collect(Collectors.toList());
    }

    /** Converte Page<Entity> em Page<DTO> (preserva paginação). */
    public static Page<MarcaDTO> toDtoPage(Page<Marca> page) {
        List<MarcaDTO> content = toDtoList(page.getContent());
        return new PageImpl<>(content, page.getPageable(), page.getTotalElements());
    }

}
