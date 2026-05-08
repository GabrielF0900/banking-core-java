package com.banco.model;

public class Conta {
    public String titular;
    private int numero;
    private double saldo;
    private Usuario usuario;

    public Conta(String titular, int numero, double saldo) {
        this.numero = numero;
        this.saldo = saldo;
        this.titular = titular;
    }

    // Getters
    public String getTitular() { return titular; }
    public int getNumero() { return numero; }
    public double getSaldo() { return saldo; }
    public Usuario getUsuario() { return usuario; }

    // Setters
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
    public void setSaldo(double saldo) { this.saldo = saldo; }


}