package com.projeto.repositories;

import com.projeto.domains.GrupoProduto;
import com.projeto.domains.Marca;
import com.projeto.domains.Produto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    Page<GrupoProduto> findByGrupoProduto_Id(Integer grupoProdutoId, Pageable pageable);
    Page<Marca> findByMarca_Id(Integer marcaId, Pageable pageable);
}