package com.projeto.services;

import com.projeto.domains.Pagamento;
import com.projeto.domains.Pedido;
import com.projeto.domains.dtos.PagamentoDTO;
import com.projeto.mappers.PagamentoMapper;
import com.projeto.repositories.PagamentoRepository;
import com.projeto.repositories.PedidoRepository;  // Adicionado
import com.projeto.services.exceptions.ObjectNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PagamentoService {

    private final PagamentoRepository pagamentoRepo;
    private final PedidoRepository pedidoRepo;  // Adicionado

    public PagamentoService(PagamentoRepository pagamentoRepo, PedidoRepository pedidoRepo) {
        this.pagamentoRepo = pagamentoRepo;
        this.pedidoRepo = pedidoRepo;  // Inicializado
    }

    public List<PagamentoDTO> findAll() {
        List<Pagamento> pagamentos = pagamentoRepo.findAll();
        return PagamentoMapper.toDtoList(pagamentos);
    }

    public Page<PagamentoDTO> findAll(Pageable pageable) {
        Page<Pagamento> pagamentosPage = pagamentoRepo.findAll(pageable);
        return pagamentosPage.map(PagamentoMapper::toDto);
    }

    public PagamentoDTO findById(Long id) {
        Pagamento pagamento = pagamentoRepo.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("Pagamento não encontrado: id=" + id));
        return PagamentoMapper.toDto(pagamento);
    }

    public PagamentoDTO create(PagamentoDTO pagamentoDTO) {
        // Buscar o Pedido pelo pedidoId
        Pedido pedido = pedidoRepo.findById(pagamentoDTO.getPedidoId())
                .orElseThrow(() -> new ObjectNotFoundException("Pedido não encontrado: id=" + pagamentoDTO.getPedidoId()));

        // Criar a entidade Pagamento com o Pedido associado
        Pagamento pagamento = PagamentoMapper.toEntity(pagamentoDTO, pedido);
        pagamento = pagamentoRepo.save(pagamento);
        return PagamentoMapper.toDto(pagamento);
    }

    public PagamentoDTO update(Long id, PagamentoDTO pagamentoDTO) {
        // Buscar o Pagamento
        Pagamento pagamento = pagamentoRepo.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("Pagamento não encontrado: id=" + id));

        // Buscar o Pedido pelo pedidoId (caso haja alteração)
        Pedido pedido = pedidoRepo.findById(pagamentoDTO.getPedidoId())
                .orElseThrow(() -> new ObjectNotFoundException("Pedido não encontrado: id=" + pagamentoDTO.getPedidoId()));

        // Atualizar os campos
        if (pagamentoDTO.getValor() != null) {
            pagamento.setValor(pagamentoDTO.getValor());
        }
        if (pagamentoDTO.getDataPagamento() != null) {
            pagamento.setDataPagamento(pagamentoDTO.getDataPagamento());
        }
        pagamento.setPedido(pedido);  // Associar o Pedido ao Pagamento

        // Salvar a entidade atualizada
        pagamento = pagamentoRepo.save(pagamento);
        return PagamentoMapper.toDto(pagamento);
    }

    public void delete(Long id) {
        Pagamento pagamento = pagamentoRepo.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("Pagamento não encontrado: id=" + id));
        pagamentoRepo.delete(pagamento);
    }
}