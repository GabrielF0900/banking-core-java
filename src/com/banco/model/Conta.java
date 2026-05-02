package com.banco.model;

public class Conta {
    public String titular;
    public int numero;
    public double saldo;

    public Conta(String titular, int numero, double saldo) {
        this.numero = numero;
        this.saldo = saldo;
        this.titular = titular;
    }

    public void exibirDados() {
        System.out.println("==== Os dados da conta do usuário são: ====");
        System.out.println("Numero" + numero);
        System.out.println("Saldo" + saldo);
        System.out.println("Titular" + titular);
    }

    public Usuario usuario;
}