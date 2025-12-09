package com.example.clientapi.service;

import com.example.clientapi.dto.ClienteRequestDTO;
import com.example.clientapi.dto.ClienteResponseDTO;
import com.example.clientapi.model.Cliente;
import com.example.clientapi.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service para gerenciamento de clientes
 * Contém as regras de negócio da aplicação
 */
@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    /**
     * Cria um novo cliente
     * @param requestDTO Dados do cliente a ser criado
     * @return ClienteResponseDTO com os dados do cliente criado
     * @throws IllegalArgumentException se o CPF já estiver cadastrado
     */
    @Transactional
    public ClienteResponseDTO criarCliente(ClienteRequestDTO requestDTO) {
        // Valida se o CPF já existe
        String cpfLimpo = requestDTO.getCpf();
        if (clienteRepository.existsByCpf(cpfLimpo)) {
            throw new IllegalArgumentException("CPF já cadastrado no sistema");
        }

        // Converte DTO para entidade
        Cliente cliente = new Cliente();
        cliente.setNome(requestDTO.getNome());
        cliente.setDataNascimento(requestDTO.getDataNascimento());
        cliente.setCelular(requestDTO.getCelular());
        cliente.setCpf(cpfLimpo);
        cliente.setNumeroPassaporte(requestDTO.getNumeroPassaporte());

        // Salva no banco
        Cliente clienteSalvo = clienteRepository.save(cliente);

        // Retorna o DTO de resposta
        return ClienteResponseDTO.fromEntity(clienteSalvo);
    }

    /**
     * Lista todos os clientes
     * @return Lista de ClienteResponseDTO
     */
    public List<ClienteResponseDTO> listarTodos() {
        return clienteRepository.findAll()
                .stream()
                .map(ClienteResponseDTO::fromEntity)
                .collect(Collectors.toList());
    }

    /**
     * Busca um cliente por ID
     * @param id ID do cliente
     * @return ClienteResponseDTO com os dados do cliente
     * @throws IllegalArgumentException se o cliente não for encontrado
     */
    public ClienteResponseDTO buscarPorId(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado com ID: " + id));
        
        return ClienteResponseDTO.fromEntity(cliente);
    }

    /**
     * Atualiza um cliente existente
     * @param id ID do cliente a ser atualizado
     * @param requestDTO Novos dados do cliente
     * @return ClienteResponseDTO com os dados atualizados
     * @throws IllegalArgumentException se o cliente não for encontrado ou CPF já estiver em uso
     */
    @Transactional
    public ClienteResponseDTO atualizarCliente(Long id, ClienteRequestDTO requestDTO) {
        // Verifica se o cliente existe
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado com ID: " + id));

        // Valida se o CPF já está sendo usado por outro cliente
        String cpfLimpo = requestDTO.getCpf();
        if (clienteRepository.existsByCpfAndIdNot(cpfLimpo, id)) {
            throw new IllegalArgumentException("CPF já cadastrado para outro cliente");
        }

        // Atualiza os dados
        cliente.setNome(requestDTO.getNome());
        cliente.setDataNascimento(requestDTO.getDataNascimento());
        cliente.setCelular(requestDTO.getCelular());
        cliente.setCpf(cpfLimpo);
        cliente.setNumeroPassaporte(requestDTO.getNumeroPassaporte());

        // Salva as alterações
        Cliente clienteAtualizado = clienteRepository.save(cliente);

        return ClienteResponseDTO.fromEntity(clienteAtualizado);
    }

    /**
     * Remove um cliente
     * @param id ID do cliente a ser removido
     * @throws IllegalArgumentException se o cliente não for encontrado
     */
    @Transactional
    public void deletarCliente(Long id) {
        if (!clienteRepository.existsById(id)) {
            throw new IllegalArgumentException("Cliente não encontrado com ID: " + id);
        }
        
        clienteRepository.deleteById(id);
    }
}
