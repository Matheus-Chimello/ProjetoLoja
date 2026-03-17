package com.projeto.services;

import com.projeto.domains.GrupoProduto;
import com.projeto.domains.dtos.GrupoProdutoDTO;
import com.projeto.mappers.GrupoProdutoMapper;
import com.projeto.repositories.GrupoProdutoRepository;
import com.projeto.services.exceptions.ObjectNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GrupoProdutoService {

    private final GrupoProdutoRepository grupoProdutoRepo;

    public GrupoProdutoService(GrupoProdutoRepository grupoProdutoRepo) {
        this.grupoProdutoRepo = grupoProdutoRepo;
    }

    public List<GrupoProdutoDTO> findAll() {
        List<GrupoProduto> grupoProduto = grupoProdutoRepo.findAll();
        return GrupoProdutoMapper.toDtoList(grupoProduto);
    }

    public Page<GrupoProdutoDTO> findAll(Pageable pageable) {
        Page<GrupoProduto> grupoProdutoPage = grupoProdutoRepo.findAll(pageable);
        return grupoProdutoPage.map(GrupoProdutoMapper::toDto);
    }

    public GrupoProdutoDTO findById(Long id) {
        GrupoProduto grupoProduto = grupoProdutoRepo.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("GrupoProduto não encontrado: id=" + id));
        return GrupoProdutoMapper.toDto(grupoProduto);
    }

    public GrupoProdutoDTO create(GrupoProdutoDTO grupoProdutoDTO) {
        GrupoProduto grupoProduto = GrupoProdutoMapper.toEntity(grupoProdutoDTO);
        grupoProduto = grupoProdutoRepo.save(grupoProduto);
        return GrupoProdutoMapper.toDto(grupoProduto);
    }

    public GrupoProdutoDTO update(Long id, GrupoProdutoDTO grupoProdutoDTO) {
        GrupoProduto grupoProduto = grupoProdutoRepo.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("GrupoProduto não encontrado: id=" + id));

        if (grupoProdutoDTO.getNome() != null) {
            grupoProduto.setNome(grupoProdutoDTO.getNome());
        }
        grupoProduto = grupoProdutoRepo.save(grupoProduto);  // Atualiza o grupoProduto no banco
        return GrupoProdutoMapper.toDto(grupoProduto);  // Retorna o DTO atualizado
    }

    public void delete(Long id) {
        GrupoProduto grupoProduto = grupoProdutoRepo.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("GrupoProduto não encontrado: id=" + id));
        grupoProdutoRepo.delete(grupoProduto);
    }
}