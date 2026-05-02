package com.banco.model;

public class Usuario {
    public String login;
    public String senha;

    public Usuario(String login, String senha, Conta novaConta) {
        this.login = login;
        this.senha = senha;
        this.conta = novaConta;
    }

    public Conta conta;
}