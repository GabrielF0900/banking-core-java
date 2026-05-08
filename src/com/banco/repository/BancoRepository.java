package com.banco.repository;

import com.banco.model.Conta;
import java.util.ArrayList;
import java.util.List;

public class BancoRepository {
    // Esta lista funcionará como o nosso "Banco de Dados" temporário
    private List<Conta> contas = new ArrayList<>();

    // Método para salvar uma conta na lista
    public void salvar(Conta conta) {
        contas.add(conta);
        System.out.println("Conta de " + conta.titular + " salva com sucesso!");
    }

    // Método para buscar todas as contas (útil para listar usuários)
    public List<Conta> listarTodas() {
        return contas;
    }

    // Método para buscar uma conta específica pelo número
    public Conta buscarPorNumero(int numero) {
        for (Conta c : contas) {
            if (c.getNumero() == numero) {
                return c;
            }
        }
        return null; // Retorna nulo se não encontrar a conta
    }
}