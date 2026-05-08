package com.banco.model;

public class Usuario {
    private String login;
    private String senha;
    private Conta conta;

    public Usuario(String login, String senha, Conta novaConta) {
        this.login = login;
        this.senha = senha;
        this.conta = novaConta;
    }

    //Adicionando Getters para acessar os dados protegidos.
    public String getLogin() {return login;}
    public String getSenha() {return senha;}
    public Conta getConta() {return conta;}

    public void setConta(Conta conta) { this.conta = conta; }
}