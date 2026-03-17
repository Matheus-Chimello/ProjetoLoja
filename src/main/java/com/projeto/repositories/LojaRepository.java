package com.projeto.repositories;

import com.projeto.domains.Cliente;
import com.projeto.domains.Loja;
import com.projeto.domains.Pedido;
import com.projeto.domains.Vendedor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LojaRepository extends JpaRepository<Loja, Long> {
    Page<Loja> findById(Integer lojaId, Pageable pageable);
    Page<Vendedor> findByVendedor_Id(Integer vendedorId, Pageable pageable);
    Page<Cliente> findByCliente_Id(Integer clienteId, Pageable pageable);
    Page<Pedido> findByPedido_Id(Integer pedidoId, Pageable pageable);
}
