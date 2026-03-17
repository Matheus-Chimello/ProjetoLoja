package com.projeto.repositories;

import com.projeto.domains.Pagamento;
import com.projeto.domains.Pedido;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PagamentoRepository extends JpaRepository<Pagamento, Long> {
    Page<Pagamento> findByPedido_Id(Integer pedidoId, Pageable pageable);
}