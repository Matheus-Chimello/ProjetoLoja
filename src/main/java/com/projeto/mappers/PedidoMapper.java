package com.projeto.mappers;

import com.projeto.domains.Cliente;
import com.projeto.domains.Pedido;
import com.projeto.domains.Produto;
import com.projeto.domains.Vendedor;
import com.projeto.domains.dtos.PedidoDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;

import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

public class PedidoMapper {

    private PedidoMapper() {}

    /* ======================= Entity -> DTO ======================= */

    /** Converte uma Entity em DTO. */
    public static PedidoDTO toDto(Pedido e) {
        if (e == null) return null;

        // Extraindo os IDs das entidades relacionadas
        Long produtoId = (e.getProduto() == null) ? null : e.getProduto().getId();
        Long vendedorId = (e.getVendedor() == null) ? null : e.getVendedor().getId();
        Long clienteId = (e.getCliente() == null) ? null : e.getCliente().getId();

        return new PedidoDTO(
                e.getId(),
                e.getDataPedido(),
                e.getObservacao(),
                produtoId,   // ID do Produto
                vendedorId,  // ID do Vendedor
                clienteId    // ID do Cliente
        );
    }

    /** Converte uma coleção de Entities em lista de DTOs. */
    public static List<PedidoDTO> toDtoList(Collection<Pedido> entities) {
        if (entities == null) return List.of();
        return entities.stream()
                .filter(Objects::nonNull)
                .map(PedidoMapper::toDto)
                .collect(Collectors.toList());
    }

    /** Converte Page<Entity> em Page<DTO> preservando a paginação. */
    public static Page<PedidoDTO> toDtoPage(Page<Pedido> page) {
        List<PedidoDTO> content = toDtoList(page.getContent());
        return new PageImpl<>(content, page.getPageable(), page.getTotalElements());
    }

    /* ======================= DTO -> Entity ======================= */

    /** Cria uma nova Entity a partir do DTO, usando as entidades resolvidas diretamente. */
    public static Pedido toEntity(PedidoDTO dto, Produto produto, Vendedor vendedor, Cliente cliente) {
        if (dto == null) return null;

        Pedido e = new Pedido();
        e.setId(dto.getId());
        e.setObservacao(dto.getObservacao());
        e.setDataPedido(dto.getDataPedido());
        e.setProduto(produto);   // Associando Produto
        e.setVendedor(vendedor); // Associando Vendedor
        e.setCliente(cliente);   // Associando Cliente

        return e;
    }

    /** Converte DTO em Entity resolvendo as referências de Produto, Vendedor e Cliente via funções. */
    public static Pedido toEntity(PedidoDTO dto, Function<Long, Produto> produtoResolver, Function<Long, Vendedor> vendedorResolver, Function<Long, Cliente> clienteResolver) {
        if (dto == null) return null;

        Produto produto = (dto.getProdutoId() == null) ? null : produtoResolver.apply(dto.getProdutoId());
        Vendedor vendedor = (dto.getVendedorId() == null) ? null : vendedorResolver.apply(dto.getVendedorId());
        Cliente cliente = (dto.getClienteId() == null) ? null : clienteResolver.apply(dto.getClienteId());

        return toEntity(dto, produto, vendedor, cliente);
    }

    /** Atualiza uma Entity existente a partir do DTO (PUT completo). */
    public static void copyToEntity(PedidoDTO dto, Pedido target, Produto produto, Vendedor vendedor, Cliente cliente) {
        if (dto == null || target == null) return;

        target.setObservacao(dto.getObservacao());
        target.setDataPedido(dto.getDataPedido());
        target.setProduto(produto);   // Atualiza Produto
        target.setVendedor(vendedor); // Atualiza Vendedor
        target.setCliente(cliente);   // Atualiza Cliente
    }

    /** Atualiza uma Entity existente a partir do DTO (PUT completo), resolvendo as entidades via função. */
    public static void copyToEntity(PedidoDTO dto, Pedido target, Function<Long, Produto> produtoResolver, Function<Long, Vendedor> vendedorResolver, Function<Long, Cliente> clienteResolver) {
        if (dto == null || target == null) return;

        Produto produto = (dto.getProdutoId() == null) ? null : produtoResolver.apply(dto.getProdutoId());
        Vendedor vendedor = (dto.getVendedorId() == null) ? null : vendedorResolver.apply(dto.getVendedorId());
        Cliente cliente = (dto.getClienteId() == null) ? null : clienteResolver.apply(dto.getClienteId());

        copyToEntity(dto, target, produto, vendedor, cliente);
    }

    /* ======================= Helpers ======================= */

    private static String trim(String s) {
        return (s == null) ? null : s.trim();
    }

}