package com.caiomachadodev.api_analise_credito;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity // Informa que a classe é uma tabela no banco, ou seja, uma entidade
public class Cliente {
    @Id // Anotação que informa que a entidade é (primary key) - chave primária, ou seja, um identificador que linka em outras tabelas
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Anotação que define que essa atributo será responsável por gerar o valor automaticamente a cada insert no banco
    private Long id;
    private String nomeCompleto;
    private String documento;
    @Enumerated(EnumType.STRING) // Sem nenhuma anotação, ele armazena um número inteiro, a posição das strings. Com essa anotação, ele armazena o nome em si, em vez dos índices
    private TipoCliente tipoCliente;
    private LocalDate dataNascimento;
    private String email;
    private String telefone;

    // Getters
    public Long getId() {
        return id;
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    public String getDocumento() {
        return documento;
    }

    public TipoCliente getTipoCliente() {
        return tipoCliente;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getEmail() {
        return email;
    }

    // Setters
    public void setNomeCompleto(String nomeCompleto) {
        this.nomeCompleto = nomeCompleto;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public void setTipoCliente(TipoCliente tipoCliente) {
        this.tipoCliente = tipoCliente;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
}
