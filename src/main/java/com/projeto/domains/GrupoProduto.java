package com.projeto.domains;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = "grupoProduto")
@SequenceGenerator(
        name = "seq_grupoProduto", // Mesmo nome usado no @GeneratedValue
        sequenceName = "seq_grupoProduto", // Nome da sequência no banco
        allocationSize = 1 // Incrementa de 1 em 1 (evita "saltos")
)
public class GrupoProduto {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_grupoProduto")
    private Long id;

    @NotBlank
    @Column(nullable = false, length = 120)
    private String nome;


    public GrupoProduto() {
    }

    public GrupoProduto(Long id, String nome) {
        this.id = id;
        this.nome = nome;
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
    
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        GrupoProduto grupoProduto = (GrupoProduto) o;
        return Objects.equals(id, grupoProduto.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
