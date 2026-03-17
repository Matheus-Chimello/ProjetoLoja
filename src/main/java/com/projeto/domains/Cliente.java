package com.projeto.domains;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.projeto.domains.enums.TipoCliente;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = "cliente")
@SequenceGenerator(
        name = "seq_cliente", // Mesmo nome usado no @GeneratedValue
        sequenceName = "seq_cliente", // Nome da sequência no banco
        allocationSize = 1 // Incrementa de 1 em 1 (evita "saltos")
)
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_cliente")
    private Long id;

    @NotBlank
    @Column(nullable = false, length = 120)
    private String nome;

    @JsonFormat(pattern = "dd/MM/yyyy")
    @Column(nullable = false)
    private LocalDate dataNasc;

    @NotBlank
    @Column(nullable = false, length = 120)
    private String email;

    @Enumerated(EnumType.STRING) // Se preferir por índice, troque para ORDINAL
    @Column(name = "status", nullable = false, length = 20)
    private TipoCliente status = TipoCliente.FISICO;


    public Cliente() {
    }

    public Cliente(Long id, String nome, LocalDate dataNasc, String email, TipoCliente status) {
        this.id = id;
        this.nome = nome;
        this.dataNasc = dataNasc;
        this.email = email;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getDataNasc() {
        return dataNasc;
    }

    public void setDataNasc(LocalDate dataNasc) {
        this.dataNasc = dataNasc;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public TipoCliente getStatus() {
        return status;
    }
    public void setStatus(TipoCliente status) {
        this.status = status;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Cliente cliente = (Cliente) o;
        return Objects.equals(id, cliente.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}