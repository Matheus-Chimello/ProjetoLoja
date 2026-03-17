package com.projeto.services;

import com.projeto.domains.Produto;
import com.projeto.domains.GrupoProduto;
import com.projeto.domains.Marca;  // Importando Marca
import com.projeto.domains.dtos.ProdutoDTO;
import com.projeto.mappers.ProdutoMapper;
import com.projeto.repositories.ProdutoRepository;
import com.projeto.repositories.GrupoProdutoRepository;
import com.projeto.repositories.MarcaRepository;  // Repositório de Marca
import com.projeto.services.exceptions.ObjectNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepo;
    private final GrupoProdutoRepository grupoProdutoRepo;
    private final MarcaRepository marcaRepo;  // Repositório de Marca

    public ProdutoService(ProdutoRepository produtoRepo, GrupoProdutoRepository grupoProdutoRepo, MarcaRepository marcaRepo) {
        this.produtoRepo = produtoRepo;
        this.grupoProdutoRepo = grupoProdutoRepo;
        this.marcaRepo = marcaRepo;
    }

    public List<ProdutoDTO> findAll() {
        List<Produto> produtos = produtoRepo.findAll();
        return ProdutoMapper.toDtoList(produtos);
    }

    public Page<ProdutoDTO> findAll(Pageable pageable) {
        Page<Produto> produtosPage = produtoRepo.findAll(pageable);
        return produtosPage.map(ProdutoMapper::toDto);
    }

    public ProdutoDTO findById(Long id) {
        Produto produto = produtoRepo.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("Produto não encontrado: id=" + id));
        return ProdutoMapper.toDto(produto);
    }

    @Transactional
    public ProdutoDTO create(ProdutoDTO produtoDTO) {
        // Verificando se o GrupoProduto existe antes de associá-lo
        GrupoProduto grupoProduto = grupoProdutoRepo.findById(produtoDTO.getGrupoProdutoId())
                .orElseThrow(() -> new ObjectNotFoundException("Grupo de Produto não encontrado: id=" + produtoDTO.getGrupoProdutoId()));

        // Verificando se a Marca existe antes de associá-la
        Marca marca = marcaRepo.findById(produtoDTO.getMarcaId())
                .orElseThrow(() -> new ObjectNotFoundException("Marca não encontrada: id=" + produtoDTO.getMarcaId()));

        // Verifique se outros campos obrigatórios não são nulos, se necessário
        if (produtoDTO.getDescricao() == null || produtoDTO.getPreco() == null || produtoDTO.getEstoque() == null) {
            throw new IllegalArgumentException("Campos obrigatórios não podem ser nulos.");
        }

        Produto produto = ProdutoMapper.toEntity(produtoDTO);
        produto.setGrupoProduto(grupoProduto); // Associando o GrupoProduto ao Produto
        produto.setMarca(marca);  // Associando a Marca ao Produto

        produto = produtoRepo.save(produto);
        return ProdutoMapper.toDto(produto);
    }

    @Transactional
    public ProdutoDTO update(Long id, ProdutoDTO produtoDTO) {
        Produto produto = produtoRepo.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("Produto não encontrado: id=" + id));

        // Atualizando o GrupoProduto se o id for fornecido
        if (produtoDTO.getGrupoProdutoId() != null) {
            GrupoProduto grupoProduto = grupoProdutoRepo.findById(produtoDTO.getGrupoProdutoId())
                    .orElseThrow(() -> new ObjectNotFoundException("Grupo de Produto não encontrado: id=" + produtoDTO.getGrupoProdutoId()));
            produto.setGrupoProduto(grupoProduto);
        }

        // Atualizando a Marca se o id for fornecido
        if (produtoDTO.getMarcaId() != null) {
            Marca marca = marcaRepo.findById(produtoDTO.getMarcaId())
                    .orElseThrow(() -> new ObjectNotFoundException("Marca não encontrada: id=" + produtoDTO.getMarcaId()));
            produto.setMarca(marca);
        }

        // Atualizando os outros campos
        if (produtoDTO.getDescricao() != null) {
            produto.setDescricao(produtoDTO.getDescricao());
        }
        if (produtoDTO.getPreco() != null) {
            produto.setPreco(produtoDTO.getPreco());
        }
        if (produtoDTO.getEstoque() != null) {
            produto.setEstoque(produtoDTO.getEstoque());
        }

        produto = produtoRepo.save(produto);  // Atualiza o produto no banco
        return ProdutoMapper.toDto(produto);  // Retorna o DTO atualizado
    }

    @Transactional
    public void delete(Long id) {
        Produto produto = produtoRepo.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("Produto não encontrado: id=" + id));
        produtoRepo.delete(produto);
    }
}