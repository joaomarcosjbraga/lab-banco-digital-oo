package br.com.bancodigital;

public final class ContaCorrente extends Conta {
    ContaCorrente(long numero, Cliente cliente) {
        super(numero, cliente);
    }

    @Override
    public String getTipo() {
        return "Conta corrente";
    }
}
