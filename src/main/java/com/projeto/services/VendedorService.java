package com.projeto.services;

import com.projeto.domains.Vendedor;
import com.projeto.domains.dtos.VendedorDTO;
import com.projeto.mappers.VendedorMapper;
import com.projeto.repositories.VendedorRepository;
import com.projeto.services.exceptions.ObjectNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VendedorService {

    private final VendedorRepository vendedorRepo;

    public VendedorService(VendedorRepository vendedorRepo) {
        this.vendedorRepo = vendedorRepo;
    }

    public List<VendedorDTO> findAll() {
        List<Vendedor> vendedor = vendedorRepo.findAll();
        return VendedorMapper.toDtoList(vendedor);
    }

    public Page<VendedorDTO> findAll(Pageable pageable) {
        Page<Vendedor> vendedorPage = vendedorRepo.findAll(pageable);
        return vendedorPage.map(VendedorMapper::toDto);
    }

    public VendedorDTO findById(Long id) {
        Vendedor vendedor = vendedorRepo.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("Vendedor não encontrado: id=" + id));
        return VendedorMapper.toDto(vendedor);
    }

    public VendedorDTO create(VendedorDTO vendedorDTO) {
        Vendedor vendedor = VendedorMapper.toEntity(vendedorDTO);
        vendedor = vendedorRepo.save(vendedor);
        return VendedorMapper.toDto(vendedor);
    }

    public VendedorDTO update(Long id, VendedorDTO vendedorDTO) {
        Vendedor vendedor = vendedorRepo.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("Vendedor não encontrado: id=" + id));

        if (vendedorDTO.getNome() != null) {
            vendedor.setNome(vendedorDTO.getNome());
        }
        if (vendedorDTO.getDataNasc() != null) {
            vendedor.setDataNasc(vendedorDTO.getDataNasc());
        }

        vendedor = vendedorRepo.save(vendedor);  // Atualiza o vendedor no banco
        return VendedorMapper.toDto(vendedor);  // Retorna o DTO atualizado
    }

    public void delete(Long id) {
        Vendedor vendedor = vendedorRepo.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("Vendedor não encontrado: id=" + id));
        vendedorRepo.delete(vendedor);
    }
}