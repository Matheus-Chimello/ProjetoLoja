package com.projeto.mappers;

import com.projeto.domains.Vendedor;
import com.projeto.domains.dtos.VendedorDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;

import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class VendedorMapper {

    private VendedorMapper() {}

    /** Converte uma Entity em DTO. */
    public static VendedorDTO toDto(Vendedor e) {
        if (e == null) return null;
        return new VendedorDTO(
                e.getId(),
                e.getNome(),
                e.getDataNasc()
        );
    }

    /** Cria uma nova Entity a partir do DTO (respeita id do DTO se presente). */
    public static Vendedor toEntity(VendedorDTO dto) {
        if (dto == null) return null;
        Vendedor e = new Vendedor();
        e.setId(dto.getId()); // se null, JPA gera; se não, usado no update
        e.setNome(dto.getNome() == null ? null : dto.getNome().trim());
        e.setDataNasc(dto.getDataNasc() == null ? null : dto.getDataNasc());
        return e;
    }

    /**
     * Copia dados do DTO para uma Entity existente (PUT “completo”).
     * Não altera o id da entidade alvo.
     */
    public static void copyToEntity(VendedorDTO dto, Vendedor target) {
        if (dto == null || target == null) return;
        target.setNome(dto.getNome() == null ? null : dto.getNome().trim());
        target.setDataNasc(dto.getDataNasc() == null ? null : dto.getDataNasc());
    }

    /** Converte uma coleção de Entities em lista de DTOs. */
    public static List<VendedorDTO> toDtoList(Collection<Vendedor> entities) {
        if (entities == null) return List.of();
        return entities.stream()
                .filter(Objects::nonNull)
                .map(VendedorMapper::toDto)
                .collect(Collectors.toList());
    }

    /** Converte uma coleção de DTOs em lista de Entities. */
    public static List<Vendedor> toEntityList(Collection<VendedorDTO> dtos) {
        if (dtos == null) return List.of();
        return dtos.stream()
                .filter(Objects::nonNull)
                .map(VendedorMapper::toEntity)
                .collect(Collectors.toList());
    }

    /** Converte Page<Entity> em Page<DTO> (preserva paginação). */
    public static Page<VendedorDTO> toDtoPage(Page<Vendedor> page) {
        List<VendedorDTO> content = toDtoList(page.getContent());
        return new PageImpl<>(content, page.getPageable(), page.getTotalElements());
    }

}
