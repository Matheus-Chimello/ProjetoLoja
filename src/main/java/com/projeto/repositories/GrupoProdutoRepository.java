package com.projeto.repositories;

import com.projeto.domains.GrupoProduto;
import com.projeto.domains.Pedido;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GrupoProdutoRepository extends JpaRepository<GrupoProduto, Long> {

}