package com.projeto.repositories;

import com.projeto.domains.Pedido;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    // Busca os pedidos associados a um produto específico
    Page<Pedido> findByProduto_Id(Integer produtoId, Pageable pageable);

    // Busca os pedidos associados a um vendedor específico
    Page<Pedido> findByVendedor_Id(Integer vendedorId, Pageable pageable);

    // Busca os pedidos associados a um cliente específico
    Page<Pedido> findByCliente_Id(Integer clienteId, Pageable pageable);
}