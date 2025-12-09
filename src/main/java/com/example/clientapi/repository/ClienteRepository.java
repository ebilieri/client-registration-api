package com.example.clientapi.repository;

import com.example.clientapi.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

/**
 * Repository para a entidade Cliente
 * Fornece métodos para acesso aos dados no banco MySQL
 */
@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    
    /**
     * Busca um cliente pelo CPF
     * @param cpf CPF do cliente (somente números)
     * @return Optional contendo o cliente se encontrado
     */
    Optional<Cliente> findByCpf(String cpf);
    
    /**
     * Verifica se existe um cliente com o CPF informado
     * @param cpf CPF do cliente (somente números)
     * @return true se existe, false caso contrário
     */
    boolean existsByCpf(String cpf);
    
    /**
     * Verifica se existe um cliente com o CPF informado, excluindo um ID específico
     * Útil para validação na atualização de clientes
     * @param cpf CPF do cliente
     * @param id ID do cliente a ser excluído da busca
     * @return true se existe outro cliente com o mesmo CPF
     */
    boolean existsByCpfAndIdNot(String cpf, Long id);
}
