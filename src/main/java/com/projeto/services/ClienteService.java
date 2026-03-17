package com.projeto.services;

import com.projeto.domains.Cliente;
import com.projeto.domains.dtos.ClienteDTO;
import com.projeto.mappers.ClienteMapper;
import com.projeto.repositories.ClienteRepository;
import com.projeto.services.exceptions.ObjectNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepo;

    public ClienteService(ClienteRepository clienteRepo) {
        this.clienteRepo = clienteRepo;
    }

    @Transactional(readOnly = true) // Transação somente leitura para otimizar a performance
    public List<ClienteDTO> findAll() {
        List<Cliente> clientes = clienteRepo.findAll();
        return ClienteMapper.toDtoList(clientes);
    }

    @Transactional(readOnly = true) // Transação somente leitura
    public Page<ClienteDTO> findAll(Pageable pageable) {
        Page<Cliente> clientesPage = clienteRepo.findAll(pageable);
        return clientesPage.map(ClienteMapper::toDto);
    }

    @Transactional(readOnly = true) // Transação somente leitura
    public ClienteDTO findById(Long id) {
        Cliente cliente = clienteRepo.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("Cliente não encontrado: id=" + id));
        return ClienteMapper.toDto(cliente);
    }

    @Transactional // Operação de criação que precisa ser transacional
    public ClienteDTO create(ClienteDTO clienteDTO) {
        // Validação do campo email
        if (clienteDTO.getEmail() == null || clienteDTO.getEmail().isBlank()) {
            throw new IllegalArgumentException("O campo 'email' não pode estar vazio.");
        }

        Cliente cliente = ClienteMapper.toEntity(clienteDTO);
        cliente = clienteRepo.save(cliente);
        return ClienteMapper.toDto(cliente);
    }

    @Transactional // Operação de atualização que também precisa ser transacional
    public ClienteDTO update(Long id, ClienteDTO clienteDTO) {
        Cliente cliente = clienteRepo.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("Cliente não encontrado: id=" + id));

        // Validação do campo email
        if (clienteDTO.getEmail() != null && clienteDTO.getEmail().isBlank()) {
            throw new IllegalArgumentException("O campo 'email' não pode estar vazio.");
        }

        if (clienteDTO.getNome() != null) {
            cliente.setNome(clienteDTO.getNome());
        }
        if (clienteDTO.getDataNasc() != null) {
            cliente.setDataNasc(clienteDTO.getDataNasc());
        }
        if (clienteDTO.getEmail() != null) {
            cliente.setEmail(clienteDTO.getEmail());
        }

        cliente = clienteRepo.save(cliente);  // Atualiza o cliente no banco
        return ClienteMapper.toDto(cliente);  // Retorna o DTO atualizado
    }

    @Transactional // Operação de delete que precisa ser transacional
    public void delete(Long id) {
        Cliente cliente = clienteRepo.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("Cliente não encontrado: id=" + id));
        clienteRepo.delete(cliente);
    }
}