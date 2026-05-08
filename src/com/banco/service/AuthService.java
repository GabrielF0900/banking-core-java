package com.banco.service;

import com.banco.model.Conta;
import com.banco.model.Usuario;
import com.banco.repository.BancoRepository;

public class AuthService {

    private BancoRepository repository;

    // Construtor: O serviço nasce precisando acessar o repositório
    public AuthService(BancoRepository repository) {
        this.repository = repository;
    }

    public Usuario fazerLogin(String loginDigitado, String senhaDigitada) {
        // Percorremos a lista de contas no repositório (Controle de Fluxo)
        for (Conta conta : repository.listarTodas()) {

            Usuario user = conta.getUsuario();

            // Verificamos se os dados digitados batem com os dados salvos
            if (user != null) {
                if (user.getLogin().equals(loginDigitado) && user.getSenha().equals(senhaDigitada)) {
                    System.out.println("Login realizado com sucesso para: " + conta.getTitular());
                    return user;
                }
            }

            System.out.println("Erro: Usuário ou senha incorretos.");
            return null; // Retorna nulo se não encontrar ninguém
        }
        return null;
    }}