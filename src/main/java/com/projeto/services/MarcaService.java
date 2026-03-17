package com.projeto.services;

import com.projeto.domains.Marca;
import com.projeto.domains.dtos.MarcaDTO;
import com.projeto.mappers.MarcaMapper;
import com.projeto.repositories.MarcaRepository;
import com.projeto.services.exceptions.ObjectNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MarcaService {

    private final MarcaRepository marcaRepo;

    public MarcaService(MarcaRepository marcaRepo) {
        this.marcaRepo = marcaRepo;
    }

    public List<MarcaDTO> findAll() {
        List<Marca> marca = marcaRepo.findAll();
        return MarcaMapper.toDtoList(marca);
    }

    public Page<MarcaDTO> findAll(Pageable pageable) {
        Page<Marca> marcaPage = marcaRepo.findAll(pageable);
        return marcaPage.map(MarcaMapper::toDto);
    }

    public MarcaDTO findById(Long id) {
        Marca marca = marcaRepo.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("Marca não encontrado: id=" + id));
        return MarcaMapper.toDto(marca);
    }

    public MarcaDTO create(MarcaDTO marcaDTO) {
        Marca marca = MarcaMapper.toEntity(marcaDTO);
        marca = marcaRepo.save(marca);
        return MarcaMapper.toDto(marca);
    }

    public MarcaDTO update(Long id, MarcaDTO marcaDTO) {
        Marca marca = marcaRepo.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("Marca não encontrado: id=" + id));

        if (marcaDTO.getNome() != null) {
            marca.setNome(marcaDTO.getNome());
        }
        marca = marcaRepo.save(marca);  // Atualiza o marca no banco
        return MarcaMapper.toDto(marca);  // Retorna o DTO atualizado
    }

    public void delete(Long id) {
        Marca marca = marcaRepo.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("Marca não encontrado: id=" + id));
        marcaRepo.delete(marca);
    }
}