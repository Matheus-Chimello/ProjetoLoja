package com.projeto.services;

import com.projeto.domains.*;
import com.projeto.domains.dtos.LojaDTO;
import com.projeto.mappers.LojaMapper;
import com.projeto.repositories.*;
import com.projeto.services.exceptions.ObjectNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class LojaService {

    private static final int MAX_PAGE_SIZE = 200; // limite de segurança

    private final LojaRepository lojaRepo;
    private final ProdutoRepository produtoRepo;
    private final VendedorRepository vendedorRepo;
    private final ClienteRepository clienteRepo;
    private final PedidoRepository pedidoRepo;

    public LojaService(LojaRepository lojaRepo, ProdutoRepository produtoRepo, ClienteRepository clienteRepo,
                       VendedorRepository vendedorRepo, PedidoRepository pedidoRepo) {
        this.lojaRepo = lojaRepo;
        this.produtoRepo = produtoRepo;
        this.clienteRepo = clienteRepo;
        this.vendedorRepo = vendedorRepo;
        this.pedidoRepo = pedidoRepo;
    }

    /* =================== READ =================== */

    @Transactional(readOnly = true)
    public List<LojaDTO> findAll() {
        return LojaMapper.toDtoList(lojaRepo.findAll());
    }

    @Transactional(readOnly = true)
    public Page<LojaDTO> findAll(Pageable pageable) {
        final Pageable effective;
        if (pageable == null || pageable.isUnpaged()) {
            effective = Pageable.unpaged();
        } else {
            effective = PageRequest.of(
                    Math.max(0, pageable.getPageNumber()),
                    Math.min(pageable.getPageSize(), MAX_PAGE_SIZE),
                    pageable.getSort()
            );
        }

        Page<Loja> page = lojaRepo.findAll(effective);
        return LojaMapper.toDtoPage(page);
    }

    @Transactional(readOnly = true)
    public LojaDTO findById(Integer id) {
        if (id == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "id é obrigatório");
        }

        return lojaRepo.findById(Long.valueOf(id))
                .map(LojaMapper::toDto)
                .orElseThrow(() -> new ObjectNotFoundException("Loja não encontrada: id=" + id));
    }

    /* =================== CREATE =================== */
    @Transactional
    public LojaDTO create(LojaDTO entidadeDTO) {

        if (entidadeDTO == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Dados da entidade são obrigatórios");
        }

        if (entidadeDTO.getProdutoId() == null || entidadeDTO.getVendedorId() == null || entidadeDTO.getClienteId() == null || entidadeDTO.getPedidoId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Ids de Produto, Vendedor, Cliente e Pedido são obrigatórios");
        }

        Produto produto = produtoRepo.findById(Long.valueOf(entidadeDTO.getProdutoId()))
                .orElseThrow(() -> new ObjectNotFoundException("Produto não encontrado: id=" + entidadeDTO.getProdutoId()));
        Vendedor vendedor = vendedorRepo.findById(Long.valueOf(entidadeDTO.getVendedorId()))
                .orElseThrow(() -> new ObjectNotFoundException("Vendedor não encontrado: id=" + entidadeDTO.getVendedorId()));
        Cliente cliente = clienteRepo.findById(Long.valueOf(entidadeDTO.getClienteId()))
                .orElseThrow(() -> new ObjectNotFoundException("Cliente não encontrado: id=" + entidadeDTO.getClienteId()));
        Pedido pedido = pedidoRepo.findById(Long.valueOf(entidadeDTO.getPedidoId()))
                .orElseThrow(() -> new ObjectNotFoundException("Pedido não encontrado: id=" + entidadeDTO.getPedidoId()));

        entidadeDTO.setId(null); // Garantir que a entidadeDTO tem um ID nulo antes de salvar
        Loja entidade;

        try {
            // Alterando a ordem dos parâmetros para Produto, Vendedor e Cliente
            entidade = LojaMapper.toEntity(entidadeDTO, produto, vendedor, cliente, pedido);
        } catch (IllegalArgumentException ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, ex.getMessage());
        }

        return LojaMapper.toDto(lojaRepo.save(entidade));
    }

    /* =================== UPDATE =================== */
    @Transactional
    public LojaDTO update(Long id, LojaDTO entidadeDTO) {

        if (entidadeDTO == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Dados da entidade são obrigatórios");
        }

        if (entidadeDTO.getProdutoId() == null || entidadeDTO.getVendedorId() == null || entidadeDTO.getClienteId() == null || entidadeDTO.getPedidoId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Ids de Produto, Vendedor, Cliente e Pedido são obrigatórios");
        }

        Produto produto = produtoRepo.findById(Long.valueOf(entidadeDTO.getProdutoId()))
                .orElseThrow(() -> new ObjectNotFoundException("Produto não encontrado: id=" + entidadeDTO.getProdutoId()));
        Vendedor vendedor = vendedorRepo.findById(Long.valueOf(entidadeDTO.getVendedorId()))
                .orElseThrow(() -> new ObjectNotFoundException("Vendedor não encontrado: id=" + entidadeDTO.getVendedorId()));
        Cliente cliente = clienteRepo.findById(Long.valueOf(entidadeDTO.getClienteId()))
                .orElseThrow(() -> new ObjectNotFoundException("Cliente não encontrado: id=" + entidadeDTO.getClienteId()));
        Pedido pedido = pedidoRepo.findById(Long.valueOf(entidadeDTO.getPedidoId()))
                .orElseThrow(() -> new ObjectNotFoundException("Pedido não encontrado: id=" + entidadeDTO.getPedidoId()));

        Loja entidade = lojaRepo.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("Loja não encontrada: id=" + id));

        entidadeDTO.setId(id); // Manter o ID para update
        try {
            // Alterando a ordem dos parâmetros para Produto, Vendedor e Cliente
            entidade = LojaMapper.toEntity(entidadeDTO, produto, vendedor, cliente, pedido);
        } catch (IllegalArgumentException ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, ex.getMessage());
        }

        return LojaMapper.toDto(lojaRepo.save(entidade));
    }

    /* =================== DELETE =================== */
    @Transactional
    public void delete(Long id) {
        if (id == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Id é obrigatório");
        }

        Loja entidade = lojaRepo.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("Loja não encontrada: id=" + id));

        lojaRepo.delete(entidade);
    }
}