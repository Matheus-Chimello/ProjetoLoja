package com.projeto.mappers;

import com.projeto.domains.Cliente;
import com.projeto.domains.dtos.ClienteDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;

import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class ClienteMapper {

    private ClienteMapper() {}

    /** Converte uma Entity em DTO. */
    public static ClienteDTO toDto(Cliente e) {
        if (e == null) return null;
        return new ClienteDTO(
                e.getId(),
                e.getNome(),
                e.getDataNasc(),
                e.getEmail());
    }

    /** Cria uma nova Entity a partir do DTO (respeita id do DTO se presente). */
    public static Cliente toEntity(ClienteDTO dto) {
        if (dto == null) return null;
        Cliente e = new Cliente();
        e.setId(dto.getId()); // se null, JPA gera; se não, usado no update
        e.setNome(dto.getNome() == null ? null : dto.getNome().trim());
        e.setDataNasc(dto.getDataNasc());
        e.setEmail(dto.getEmail()); // Adicione o mapeamento do email
        return e;
    }

    /**
     * Copia dados do DTO para uma Entity existente (PUT “completo”).
     * Não altera o id da entidade alvo.
     */
    public static void copyToEntity(ClienteDTO dto, Cliente target) {
        if (dto == null || target == null) return;
        target.setNome(dto.getNome() == null ? null : dto.getNome().trim());
        target.setDataNasc(dto.getDataNasc());
    }

    /** Converte uma coleção de Entities em lista de DTOs. */
    public static List<ClienteDTO> toDtoList(Collection<Cliente> entities) {
        if (entities == null) return List.of();
        return entities.stream()
                .filter(Objects::nonNull)
                .map(ClienteMapper::toDto)
                .collect(Collectors.toList());
    }

    /** Converte uma coleção de DTOs em lista de Entities. */
    public static List<Cliente> toEntityList(Collection<ClienteDTO> dtos) {
        if (dtos == null) return List.of();
        return dtos.stream()
                .filter(Objects::nonNull)
                .map(ClienteMapper::toEntity)
                .collect(Collectors.toList());
    }

    /** Converte Page<Entity> em Page<DTO> (preserva paginação). */
    public static Page<ClienteDTO> toDtoPage(Page<Cliente> page) {
        List<ClienteDTO> content = toDtoList(page.getContent());
        return new PageImpl<>(content, page.getPageable(), page.getTotalElements());
    }
}