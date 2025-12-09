package com.example.clientapi.dto;

import com.example.clientapi.validator.ValidCpf;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

/**
 * DTO para requisição de criação/atualização de cliente
 * Usado nos endpoints POST e PUT
 */
@Schema(description = "Dados para criação ou atualização de cliente")
public class ClienteRequestDTO {

    @Schema(description = "Nome completo do cliente", example = "João Silva", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "Nome é obrigatório")
    @Size(min = 3, message = "Nome deve ter no mínimo 3 caracteres")
    private String nome;

    @Schema(description = "Data de nascimento do cliente", example = "1990-05-15", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "Data de nascimento é obrigatória")
    @PastOrPresent(message = "Data de nascimento não pode ser futura")
    private LocalDate dataNascimento;

    @Schema(description = "Celular com DDD (apenas números)", example = "11987654321", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "Celular é obrigatório")
    @Pattern(regexp = "\\d{10,11}", message = "Celular deve conter 10 ou 11 dígitos numéricos (DDD + número)")
    private String celular;

    @Schema(description = "CPF do cliente (apenas números, com validação de dígitos verificadores)", example = "12345678909", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "CPF é obrigatório")
    @ValidCpf(message = "CPF inválido - verifique os dígitos verificadores")
    private String cpf;

    @Schema(description = "Número do passaporte (opcional)", example = "AB123456", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @Size(min = 6, message = "Número do passaporte deve ter no mínimo 6 caracteres")
    private String numeroPassaporte;

    // Construtores
    public ClienteRequestDTO() {
    }

    public ClienteRequestDTO(String nome, LocalDate dataNascimento, String celular, String cpf, String numeroPassaporte) {
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.celular = celular;
        this.cpf = cpf;
        this.numeroPassaporte = numeroPassaporte;
    }

    // Getters e Setters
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
        // Remove caracteres não numéricos antes de salvar
        this.cpf = cpf != null ? cpf.replaceAll("[^0-9]", "") : null;
    }

    public String getNumeroPassaporte() {
        return numeroPassaporte;
    }

    public void setNumeroPassaporte(String numeroPassaporte) {
        this.numeroPassaporte = numeroPassaporte;
    }
}
