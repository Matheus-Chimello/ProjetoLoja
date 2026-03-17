package com.projeto.mappers;

import com.projeto.domains.*;
import com.projeto.domains.dtos.LojaDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;

import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

public class LojaMapper {

    private LojaMapper() {}

    /* ======================= Entity -> DTO ======================= */

    /** Converte uma Entity em DTO. */
    public static LojaDTO toDto(Loja e) {
        if (e == null) return null;

        Long idDto = e.getId();

        Long produtoId = (e.getProduto() == null) ? null : e.getProduto().getId();
        Long vendedorId = (e.getVendedor() == null) ? null : e.getVendedor().getId();
        Long clienteId = (e.getCliente() == null) ? null : e.getCliente().getId();
        Long pedidoId = (e.getPedido() == null) ? null : e.getPedido().getId();

        return new LojaDTO(
                idDto,
                e.getDataCadastro(),
                e.getNome(),
                produtoId,
                vendedorId,
                clienteId,
                pedidoId

        );
    }

    /** Converte uma coleção de Entities em lista de DTOs. */
    public static List<LojaDTO> toDtoList(Collection<Loja> entities) {
        if (entities == null) return List.of();
        return entities.stream()
                .filter(Objects::nonNull)
                .map(LojaMapper::toDto)
                .collect(Collectors.toList());
    }

    /** Converte Page<Entity> em Page<DTO> preservando a paginação. */
    public static Page<LojaDTO> toDtoPage(Page<Loja> page) {
        List<LojaDTO> content = toDtoList(page.getContent());
        return new PageImpl<>(content, page.getPageable(), page.getTotalElements());
    }

    /* ======================= DTO -> Entity ======================= */

    /** Cria uma nova Entity a partir do DTO, usando as entidades resolvidas diretamente. */
    public static Loja toEntity(LojaDTO dto, Produto produto, Vendedor vendedor, Cliente cliente, Pedido pedido) {
        if (dto == null) return null;

        Loja e = new Loja();
        e.setId(dto.getId());
        e.setDataCadastro(dto.getDataCadastro());
        e.setNome(dto.getNome());
        e.setProduto(produto);
        e.setVendedor(vendedor);
        e.setCliente(cliente);
        e.setPedido(pedido);

        return e;
    }

    /** Converte DTO em Entity resolvendo as referências de Produto, Vendedor e Cliente via funções. */
    public static Loja toEntity(LojaDTO dto, Function<Long, Produto> produtoResolver, Function<Long, Vendedor> vendedorResolver, Function<Long, Cliente> clienteResolver, Function<Long, Pedido> pedidoResolver) {
        if (dto == null) return null;
        Produto produto = (dto.getProdutoId() == null) ? null : produtoResolver.apply(dto.getProdutoId());
        Vendedor vendedor = (dto.getVendedorId() == null) ? null : vendedorResolver.apply(dto.getVendedorId());
        Cliente cliente = (dto.getClienteId() == null) ? null : clienteResolver.apply(dto.getClienteId());
        Pedido pedido = (dto.getPedidoId() == null) ? null : pedidoResolver.apply(dto.getPedidoId());

        return toEntity(dto, produto, vendedor, cliente, pedido);
    }

    /** Atualiza uma Entity existente a partir do DTO (PUT completo). */
    public static void copyToEntity(LojaDTO dto, Loja target, Produto produto, Vendedor vendedor, Cliente cliente,  Pedido pedido) {
        if (dto == null || target == null) return;

        target.setDataCadastro(dto.getDataCadastro());
        target.setNome(dto.getNome());
        target.setProduto(produto);
        target.setVendedor(vendedor);
        target.setCliente(cliente);
        target.setPedido(pedido);
    }

    /** Atualiza uma Entity existente a partir do DTO (PUT completo), resolvendo as entidades via função. */
    public static void copyToEntity(LojaDTO dto, Loja target, Function<Long, Produto> produtoResolver, Function<Long, Vendedor> vendedorResolver, Function<Long, Cliente> clienteResolver,  Function<Long, Pedido> pedidoResolver) {
        if (dto == null || target == null) return;
        Produto produto = (dto.getProdutoId() == null) ? null : produtoResolver.apply(dto.getProdutoId());
        Vendedor vendedor = (dto.getVendedorId() == null) ? null : vendedorResolver.apply(dto.getVendedorId());
        Cliente cliente = (dto.getClienteId() == null) ? null : clienteResolver.apply(dto.getClienteId());
        Pedido pedido = (dto.getPedidoId() == null) ? null : pedidoResolver.apply(dto.getPedidoId());

        copyToEntity(dto, target, produto, vendedor, cliente, pedido);
    }

    /* ======================= Helpers ======================= */

    private static String trim(String s) {
        return (s == null) ? null : s.trim();
    }

}