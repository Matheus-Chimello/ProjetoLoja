package com.projeto.domains.dtos;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.Objects;

public class LojaDTO {

    public interface Create {}
    public interface Update {}

    @Null(groups = LojaDTO.Create.class, message = "Id deve ser omitido na criação")
    @NotNull(groups = LojaDTO.Update.class, message = "Id é obrigatório na atualização")
    private Long id;

    @NotNull(message = "Data de Cadastro da Loja é obrigatória")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dataCadastro = LocalDate.now();

    @NotBlank(message = "Nome da Loja é obrigatório")
    @Size(max = 120, message = "Nome deve ter no máximo 120 caracteres")
    private String nome;

    @NotNull(message = "Vendedor é obrigatório")
    private Long vendedorId;

    @NotNull(message = "Cliente é obrigatório")
    private Long clienteId;

    @NotNull(message = "Produto é obrigatório")
    private Long produtoId;

    @NotNull(message = "Pedido é obrigatório")
    private Long pedidoId;

    public LojaDTO() {}

    public LojaDTO(Long id, LocalDate dataCadastro, String nome, Long vendedorId, Long clienteId, Long produtoId, Long pedidoId) {
        this.id = id;
        this.dataCadastro = dataCadastro;
        this.nome = nome;
        this.vendedorId = vendedorId;
        this.clienteId = clienteId;
        this.produtoId = produtoId;
        this.pedidoId = pedidoId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(LocalDate dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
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

    public Long getPedidoId() {
        return pedidoId;
    }

    public void setPedidoId(Long pedidoId) {
        this.pedidoId = pedidoId;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        LojaDTO lojaDTO = (LojaDTO) o;
        return Objects.equals(id, lojaDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}