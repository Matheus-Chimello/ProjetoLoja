package com.projeto.domains.dtos;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.util.Objects;

public class ProdutoDTO {

    public interface Create {}
    public interface Update {}

    @Null(groups = Create.class, message = "Id deve ser omitido na criação")
    @NotNull(groups = Update.class, message = "Id é obrigatório na atualização")
    private Long id;

    @NotBlank(message = "Nome é obrigatório")
    @Size(max = 120, message = "Nome deve ter no máximo 120 caracteres")
    private String descricao;

    @Digits(integer = 12, fraction = 3, message = "Preço pode ter no máximo 12 inteiros e 3 decimais")
    @PositiveOrZero(message = "Preço não pode ser negativo")
    private BigDecimal preco;

    @Digits(integer = 12, fraction = 3, message = "Estoque pode ter no máximo 12 inteiros e 3 decimais")
    @PositiveOrZero(message = "Estoque não pode ser negativo")
    private BigDecimal estoque;

    @NotNull(message = "Grupo é obrigatório")
    private Long grupoProdutoId;

    @NotNull(message = "Marca é obrigatório")
    private Long marcaId;




    public ProdutoDTO() {}

    public ProdutoDTO(Long id, String descricao, BigDecimal preco, BigDecimal estoque, Long grupoProdutoId,  Long marcaId) {
        this.id = id;
        this.descricao = descricao;
        this.preco = preco;
        this.estoque = estoque;
        this.grupoProdutoId = grupoProdutoId;
        this.marcaId = marcaId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    public BigDecimal getEstoque() {
        return estoque;
    }

    public void setEstoque(BigDecimal estoque) {
        this.estoque = estoque;
    }

    public Long getGrupoProdutoId() {
        return grupoProdutoId;
    }
    public void setGrupoProdutoId(Long grupoProdutoId) {
        this.grupoProdutoId = grupoProdutoId;
    }
    public Long getMarcaId() {
        return marcaId;
    }
    public void setMarcaId(Long marcaId) {
        this.marcaId = marcaId;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ProdutoDTO that = (ProdutoDTO) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}