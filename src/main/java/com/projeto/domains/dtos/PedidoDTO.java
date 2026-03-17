package com.projeto.domains.dtos;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.Objects;

public class PedidoDTO {

    public interface Create {
    }

    public interface Update {
    }

    @Null(groups = PedidoDTO.Create.class, message = "Id deve ser omitido na criação")
    @NotNull(groups = PedidoDTO.Update.class, message = "Id é obrigatório na atualização")
    private Long id;

    @NotNull(message = "Data do Pedido é obrigatório")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dataPedido = LocalDate.now();

    @NotBlank(message = "Observação é obrigatório")
    @Size(max = 120, message = "Observação deve ter no máximo 120 caracteres")
    private String observacao;

    @NotNull(message = "Vendedor é obrigatório")
    private Long vendedorId;

    @NotNull(message = "Cliente é obrigatório")
    private Long clienteId;

    @NotNull(message = "Produto é obrigatório")
    private Long produtoId;


    public PedidoDTO() {
    }

    public PedidoDTO(Long id, LocalDate dataPedido, String observacao, Long vendedorId, Long clienteId, Long produtoId) {
        this.id = id;
        this.dataPedido = dataPedido;
        this.observacao = observacao;
        this.vendedorId = vendedorId;
        this.clienteId = clienteId;
        this.produtoId = produtoId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDataPedido() {
        return dataPedido;
    }

    public void setDataPedido(LocalDate dataPedido) {
        this.dataPedido = dataPedido;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public Long getVendedorId() {
        return vendedorId;
    }

    public void setVendedorId(Long vendedorId) {
        this.vendedorId = vendedorId;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public Long getProdutoId() {
        return produtoId;
    }

    public void setProdutoId(Long produtoId) {
        this.produtoId = produtoId;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        PedidoDTO pedidoDTO = (PedidoDTO) o;
        return Objects.equals(id, pedidoDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}