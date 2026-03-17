package com.projeto.domains.dtos;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

public class PagamentoDTO {

    public interface Create {}
    public interface Update {}

    @Null(groups = Create.class, message = "Id deve ser omitido na criação")
    @NotNull(groups = Update.class, message = "Id é obrigatório na atualização")
    private Long id;

    @Digits(integer = 12, fraction = 3, message = "Preço pode ter no máximo 12 inteiros e 3 decimais")
    @PositiveOrZero(message = "Preço não pode ser negativo")
    private BigDecimal valor;

    @NotNull(message = "Data do Pedido é obrigatório")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dataPagamento = LocalDate.now();

    @NotNull(message = "Pedido é obrigatório")
    private Long pedidoId;

    public PagamentoDTO() {}

    public PagamentoDTO(Long id, BigDecimal valor, LocalDate dataPagamento, Long pedidoId) {
        this.id = id;
        this.valor = valor;
        this.dataPagamento = dataPagamento;
        this.pedidoId = pedidoId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public LocalDate getDataPagamento() {
        return dataPagamento;
    }

    public void setDataPagamento(LocalDate dataPagamento) {
        this.dataPagamento = dataPagamento;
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
        PagamentoDTO that = (PagamentoDTO) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}