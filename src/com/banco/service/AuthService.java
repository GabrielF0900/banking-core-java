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

            // Verificamos se os dados digitados batem com os dados salvos
            if (conta.usuario.login.equals(loginDigitado) && conta.usuario.senha.equals(senhaDigitada)) {
                System.out.println("Login realizado com sucesso para: " + conta.titular);
                return conta.usuario;
            }
        }

        System.out.println("Erro: Usuário ou senha incorretos.");
        return null; // Retorna nulo se não encontrar ninguém
    }
}