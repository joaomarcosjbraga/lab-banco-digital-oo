package br.com.bancodigital;

public final class ContaPoupanca extends Conta {
    ContaPoupanca(long numero, Cliente cliente) {
        super(numero, cliente);
    }

    @Override
    public String getTipo() {
        return "Conta poupança";
    }
}
