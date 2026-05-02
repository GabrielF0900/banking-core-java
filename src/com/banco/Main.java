package com.banco;

import com.banco.model.Usuario;
import com.banco.model.Conta;
import com.banco.repository.BancoRepository;
import com.banco.service.AuthService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BancoRepository repository = new BancoRepository();
        AuthService authService = new AuthService(repository);

        // --- FASE DE REGISTRO ---
        System.out.println("===== CADASTRO DE NOVA CONTA =====");
        System.out.print("Nome do Titular: ");
        String titular = sc.nextLine();
        System.out.print("Número da Conta: ");
        int numero = sc.nextInt();
        System.out.print("Saldo Inicial: ");
        double saldo = sc.nextDouble();
        sc.nextLine(); // Limpa buffer

        System.out.println("===== DEFINIÇÃO DE ACESSO =====");
        System.out.print("Defina seu login: ");
        String meuLogin = sc.nextLine();
        System.out.print("Defina sua senha: ");
        String minhaSenha = sc.nextLine();

        Conta novaConta = new Conta(titular, numero, saldo);
        Usuario novoUsuario = new Usuario(meuLogin, minhaSenha, novaConta);
        novaConta.usuario = novoUsuario;
        repository.salvar(novaConta);

        // --- FASE DE LOGIN ---
        System.out.println("\n===== TESTE DE LOGIN =====");
        System.out.print("Login: ");
        String loginBusca = sc.nextLine();
        System.out.print("Senha: ");
        String senhaBusca = sc.nextLine();

        Usuario logado = authService.fazerLogin(loginBusca, senhaBusca);

        // --- MENU DE SESSÃO ---
        if (logado != null) {
            int opcao = 0;
            while (opcao != 3) {
                System.out.println("\n===== MENU DO CLIENTE =====");
                System.out.println("1 - Ver Saldo");
                System.out.println("2 - Sacar");
                System.out.println("3 - Sair");
                System.out.print("Escolha uma opção: ");
                opcao = sc.nextInt();

                switch (opcao) {
                    case 1 -> System.out.println("Saldo atual: R$ " + logado.conta.saldo);
                    case 2 -> {
                        System.out.print("Valor do saque: ");
                        double valor = sc.nextDouble();
                        // Aqui chamaremos o ContaService em breve
                        System.out.println("Processando saque de R$ " + valor);
                    }
                    case 3 -> System.out.println("Saindo... Obrigado por usar nosso banco!");
                    default -> System.out.println("Opção inválida!");
                }
            }
        }
    }
}