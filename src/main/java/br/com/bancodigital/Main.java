package br.com.bancodigital;

import java.math.BigDecimal;

public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        BancoDigital banco = new BancoDigital();
        Cliente cliente = new Cliente("João Silva");

        Conta corrente = banco.abrirContaCorrente(cliente);
        Conta poupanca = banco.abrirContaPoupanca(cliente);

        corrente.depositar(new BigDecimal("250.00"));
        banco.transferir(corrente, poupanca, new BigDecimal("75.50"));

        System.out.println("=== Extratos ===");
        corrente.imprimirExtrato();
        poupanca.imprimirExtrato();
    }
}
