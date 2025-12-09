package com.example.clientapi.dto;

import com.example.clientapi.model.Cliente;
import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDate;

/**
 * DTO para resposta de cliente
 * Usado para retornar dados do cliente nos endpoints GET
 */
@Schema(description = "Dados do cliente retornados pela API")
public class ClienteResponseDTO {

    @Schema(description = "ID único do cliente", example = "1")
    private Long id;
    
    @Schema(description = "Nome completo do cliente", example = "João Silva")
    private String nome;
    
    @Schema(description = "Data de nascimento do cliente", example = "1990-05-15")
    private LocalDate dataNascimento;
    
    @Schema(description = "Celular com DDD", example = "11987654321")
    private String celular;
    
    @Schema(description = "CPF formatado", example = "123.456.789-09")
    private String cpf;
    
    @Schema(description = "Número do passaporte", example = "AB123456")
    private String numeroPassaporte;

    // Construtores
    public ClienteResponseDTO() {
    }

    public ClienteResponseDTO(Long id, String nome, LocalDate dataNascimento, String celular, String cpf, String numeroPassaporte) {
        this.id = id;
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.celular = celular;
        this.cpf = cpf;
        this.numeroPassaporte = numeroPassaporte;
    }

    /**
     * Converte uma entidade Cliente em ClienteResponseDTO
     */
    public static ClienteResponseDTO fromEntity(Cliente cliente) {
        return new ClienteResponseDTO(
            cliente.getId(),
            cliente.getNome(),
            cliente.getDataNascimento(),
            cliente.getCelular(),
            formatarCpf(cliente.getCpf()),
            cliente.getNumeroPassaporte()
        );
    }

    /**
     * Formata o CPF para exibição: 000.000.000-00
     */
    private static String formatarCpf(String cpf) {
        if (cpf == null || cpf.length() != 11) {
            return cpf;
        }
        return cpf.substring(0, 3) + "." + 
               cpf.substring(3, 6) + "." + 
               cpf.substring(6, 9) + "-" + 
               cpf.substring(9, 11);
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getNumeroPassaporte() {
        return numeroPassaporte;
    }

    public void setNumeroPassaporte(String numeroPassaporte) {
        this.numeroPassaporte = numeroPassaporte;
    }
}
