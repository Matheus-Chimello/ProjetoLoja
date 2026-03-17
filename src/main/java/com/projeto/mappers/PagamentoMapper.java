package com.projeto.mappers;

import com.projeto.domains.Pagamento;
import com.projeto.domains.Pedido;
import com.projeto.domains.dtos.PagamentoDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;

import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class PagamentoMapper {

    private PagamentoMapper() {}

    /** Converte uma Entity em DTO. */
    public static PagamentoDTO toDto(Pagamento e) {
        if (e == null) return null;

        Long pedidoId = (e.getPedido() == null) ? null : e.getPedido().getId();

        return new PagamentoDTO(
                e.getId(),
                e.getValor(),
                e.getDataPagamento(),
                pedidoId  // Aqui você envia o ID do Pedido
        );
    }

    /** Cria uma nova Entity a partir do DTO (respeita id do DTO se presente). */
    public static Pagamento toEntity(PagamentoDTO dto, Pedido pedido) {
        if (dto == null) return null;
        Pagamento e = new Pagamento();
        e.setId(dto.getId());  // se null, JPA gera; se não, usado no update
        e.setValor(dto.getValor() == null ? null : dto.getValor());
        e.setDataPagamento(dto.getDataPagamento() == null ? null : dto.getDataPagamento());
        e.setPedido(pedido);  // Associa o Pedido à entidade

        return e;
    }

    /**
     * Copia dados do DTO para uma Entity existente (PUT “completo”).
     * Não altera o id da entidade alvo.
     */
    public static void copyToEntity(PagamentoDTO dto, Pagamento target, Pedido pedido) {
        if (dto == null || target == null) return;
        target.setValor(dto.getValor() == null ? null : dto.getValor());
        target.setDataPagamento(dto.getDataPagamento() == null ? null : dto.getDataPagamento());
        target.setPedido(pedido);  // Associa o Pedido à entidade
    }

    /** Converte uma coleção de Entities em lista de DTOs. */
    public static List<PagamentoDTO> toDtoList(Collection<Pagamento> entities) {
        if (entities == null) return List.of();
        return entities.stream()
                .filter(Objects::nonNull)
                .map(PagamentoMapper::toDto)
                .collect(Collectors.toList());
    }

    /** Converte uma coleção de DTOs em lista de Entities. */
    public static List<Pagamento> toEntityList(Collection<PagamentoDTO> dtos, Pedido pedido) {
        if (dtos == null) return List.of();
        return dtos.stream()
                .filter(Objects::nonNull)
                .map(dto -> toEntity(dto, pedido))  // Passando o Pedido
                .collect(Collectors.toList());
    }

    /** Converte Page<Entity> em Page<DTO> (preserva paginação). */
    public static Page<PagamentoDTO> toDtoPage(Page<Pagamento> page) {
        List<PagamentoDTO> content = toDtoList(page.getContent());
        return new PageImpl<>(content, page.getPageable(), page.getTotalElements());
    }
}