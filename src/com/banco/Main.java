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

        // Criando os objetos
        Conta novaConta = new Conta(titular, numero, saldo);
        Usuario novoUsuario = new Usuario(meuLogin, minhaSenha, novaConta);

        // VINCULANDO: Usando o Setter corretamente (Ajuste do erro anterior)
        novaConta.setUsuario(novoUsuario);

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
                    case 1 -> {
                        // Navegação segura via Getters
                        double saldoAtual = logado.getConta().getSaldo();
                        System.out.println("Saldo atual: R$ " + saldoAtual);
                    }
                    case 2 -> {
                        System.out.print("Valor do saque: ");
                        double valor = sc.nextDouble();

                        // Lógica de Saque (Pode ser movida para um Service depois)
                        if (valor > 0 && valor <= logado.getConta().getSaldo()) {
                            double novoSaldo = logado.getConta().getSaldo() - valor;
                            logado.getConta().setSaldo(novoSaldo); // Usando Setter para atualizar
                            System.out.println("Saque de R$ " + valor + " realizado com sucesso!");
                        } else {
                            System.out.println("Erro: Saldo insuficiente ou valor inválido.");
                        }
                    }
                    case 3 -> System.out.println("Saindo... Obrigado por usar nosso banco!");
                    default -> System.out.println("Opção inválida!");
                }
            }
        }
        sc.close();
    }
}