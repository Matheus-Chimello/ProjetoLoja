package com.projeto.domains;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name="loja")
@SequenceGenerator(
        name = "seq_loja", // mesmo nome usado no @GeneratedValue
        sequenceName = "seq_loja", // nome da sequência no banco
        allocationSize = 1 // incrementa de 1 em 1 (evita “saltos”)
)
public class Loja {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_loja")
    private Long id;

    @JsonFormat(pattern = "dd/MM/yyyy")
    @Column(nullable = false)
    private LocalDate dataCadastro;

    @NotBlank
    @Column(nullable = false, length = 120)
    private String nome;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idProduto", nullable = false)
    private Produto produto; // Alterado para "produto" (singular)

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idVendedor", nullable = false)
    private Vendedor vendedor; // Alterado para "vendedor" (singular)

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idCliente", nullable = false)
    private Cliente cliente; // Alterado para "cliente" (singular)

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idPedido", nullable = false)
    private Pedido pedido; // Alterado para "pedido" (singular)

    public Loja() {
    }

    public Loja(Long id, LocalDate dataCadastro, String nome, Produto produto, Vendedor vendedor, Cliente cliente, Pedido pedido) {
        this.id = id;
        this.dataCadastro = dataCadastro;
        this.nome = nome;
        this.produto = produto;
        this.vendedor = vendedor;
        this.cliente = cliente;
        this.pedido = pedido;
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

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public Vendedor getVendedor() {
        return vendedor;
    }

    public void setVendedor(Vendedor vendedor) {
        this.vendedor = vendedor;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Loja loja = (Loja) o;
        return Objects.equals(id, loja.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}