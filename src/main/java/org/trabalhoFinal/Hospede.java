package org.trabalhoFinal;

import java.util.Date;

public class Hospede {

    private String cpf;
    private String nome;
    private Date dataNascimento;
    private String email;
    private String celular;
    private String nivelFidelidade;

    public Hospede(String cpf, String nome) {
        if (cpf == null || cpf.equals("")) {
            throw new IllegalArgumentException("CPF inválido");
        }
        if (nome == null || nome.equals("")) {
            throw new IllegalArgumentException("Nome inválido");
        }
        this.cpf = cpf;
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public String getNome() {
        return nome;
    }

    public Date getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(Date dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public String getNivelFidelidade() {
        return nivelFidelidade;
    }

    public void setNivelFidelidade(String nivelFidelidade) {
        this.nivelFidelidade = nivelFidelidade;
    }
}
