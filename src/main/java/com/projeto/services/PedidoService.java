package com.projeto.services;

import com.projeto.domains.Pedido;
import com.projeto.domains.Produto;
import com.projeto.domains.Cliente;
import com.projeto.domains.Vendedor;
import com.projeto.domains.dtos.PedidoDTO;
import com.projeto.mappers.PedidoMapper;
import com.projeto.repositories.ClienteRepository;
import com.projeto.repositories.PedidoRepository;
import com.projeto.repositories.ProdutoRepository;
import com.projeto.repositories.VendedorRepository;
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
public class PedidoService {

    private static final int MAX_PAGE_SIZE = 200; // limite de segurança

    private final PedidoRepository pedidoRepo;
    private final ProdutoRepository produtoRepo;
    private final VendedorRepository vendedorRepo;
    private final ClienteRepository clienteRepo;

    public PedidoService(PedidoRepository pedidoRepo, ProdutoRepository produtoRepo, ClienteRepository clienteRepo, VendedorRepository vendedorRepo) {
        this.pedidoRepo = pedidoRepo;
        this.produtoRepo = produtoRepo;
        this.clienteRepo = clienteRepo;
        this.vendedorRepo = vendedorRepo;
    }

    /* =================== READ =================== */

    /** Não paginado, sem filtro */
    @Transactional(readOnly = true)
    public List<PedidoDTO> findAll() {
        return PedidoMapper.toDtoList(pedidoRepo.findAll());
    }

    /** Paginado, sem filtro (real, no banco) */
    @Transactional(readOnly = true)
    public Page<PedidoDTO> findAll(Pageable pageable) {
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

        Page<Pedido> page = pedidoRepo.findAll(effective);
        return PedidoMapper.toDtoPage(page);
    }

    /** Paginado, filtrando por grupo */
    @Transactional(readOnly = true)
    public Page<PedidoDTO> findAllByProduto(Integer produtoId, Pageable pageable) {
        if (produtoId == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "produtoId é obrigatório");
        }

        // valida existência do produto para erro claro
        if (!produtoRepo.existsById(Long.valueOf(produtoId))) {
            throw new ObjectNotFoundException("Produto não encontrado: id=" + produtoId);
        }

        // ✅ trate unpaged aqui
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

        Page<Pedido> page = pedidoRepo.findByProduto_Id(produtoId, effective);
        return PedidoMapper.toDtoPage(page);
    }

    /** Não paginado, filtrando por produto (reaproveita o paginado com unpaged) */
    @Transactional(readOnly = true)
    public List<PedidoDTO> findAllByProduto(Integer produtoId) {
        return findAllByProduto(produtoId, Pageable.unpaged()).getContent();
    }

    @Transactional(readOnly = true)
    public PedidoDTO findById(Integer id) {
        if (id == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "id é obrigatório");
        }

        return pedidoRepo.findById(Long.valueOf(id))
                .map(PedidoMapper::toDto)
                .orElseThrow(() -> new ObjectNotFoundException("Pedido não encontrado: id=" + id));
    }

    /* =================== CREATE =================== */
    @Transactional
    public PedidoDTO create(PedidoDTO entidadeDTO) {

        if (entidadeDTO == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Dados da entidade são obrigatórios");
        }

        if (entidadeDTO.getProdutoId() == null || entidadeDTO.getVendedorId() == null || entidadeDTO.getClienteId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Ids de Produto, Vendedor e Cliente são obrigatórios");
        }

        Produto produto = produtoRepo.findById(Long.valueOf(entidadeDTO.getProdutoId()))
                .orElseThrow(() -> new ObjectNotFoundException("Produto não encontrado: id=" + entidadeDTO.getProdutoId()));
        Vendedor vendedor = vendedorRepo.findById(Long.valueOf(entidadeDTO.getVendedorId()))
                .orElseThrow(() -> new ObjectNotFoundException("Vendedor não encontrado: id=" + entidadeDTO.getVendedorId()));
        Cliente cliente = clienteRepo.findById(Long.valueOf(entidadeDTO.getClienteId()))
                .orElseThrow(() -> new ObjectNotFoundException("Cliente não encontrado: id=" + entidadeDTO.getClienteId()));

        entidadeDTO.setId(null); // Garantir que a entidadeDTO tem um ID nulo antes de salvar
        Pedido entidade;

        try {
            // Alterando a ordem dos parâmetros para Produto, Vendedor e Cliente
            entidade = PedidoMapper.toEntity(entidadeDTO, produto, vendedor, cliente);
        } catch (IllegalArgumentException ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, ex.getMessage());
        }

        return PedidoMapper.toDto(pedidoRepo.save(entidade));
    }

    /* =================== UPDATE =================== */
    @Transactional
    public PedidoDTO update(Long id, PedidoDTO entidadeDTO) {

        if (entidadeDTO == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Dados da entidade são obrigatórios");
        }

        if (entidadeDTO.getProdutoId() == null || entidadeDTO.getVendedorId() == null || entidadeDTO.getClienteId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Ids de Produto, Vendedor e Cliente são obrigatórios");
        }

        Produto produto = produtoRepo.findById(Long.valueOf(entidadeDTO.getProdutoId()))
                .orElseThrow(() -> new ObjectNotFoundException("Produto não encontrado: id=" + entidadeDTO.getProdutoId()));
        Vendedor vendedor = vendedorRepo.findById(Long.valueOf(entidadeDTO.getVendedorId()))
                .orElseThrow(() -> new ObjectNotFoundException("Vendedor não encontrado: id=" + entidadeDTO.getVendedorId()));
        Cliente cliente = clienteRepo.findById(Long.valueOf(entidadeDTO.getClienteId()))
                .orElseThrow(() -> new ObjectNotFoundException("Cliente não encontrado: id=" + entidadeDTO.getClienteId()));

        Pedido entidade = pedidoRepo.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("Pedido não encontrado: id=" + id));

        entidadeDTO.setId(id); // Manter o ID para update
        try {
            // Alterando a ordem dos parâmetros para Produto, Vendedor e Cliente
            entidade = PedidoMapper.toEntity(entidadeDTO, produto, vendedor, cliente);
        } catch (IllegalArgumentException ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, ex.getMessage());
        }

        return PedidoMapper.toDto(pedidoRepo.save(entidade));
    }

    /* =================== DELETE =================== */
    @Transactional
    public void delete(Long id) {
        if (id == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Id é obrigatório");
        }

        Pedido entidade = pedidoRepo.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("Pedido não encontrado: id=" + id));

        pedidoRepo.delete(entidade);
    }
}