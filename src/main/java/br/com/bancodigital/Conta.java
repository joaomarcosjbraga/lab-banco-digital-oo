package br.com.bancodigital;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public abstract class Conta {
    private final long numero;
    private final Cliente cliente;
    private BigDecimal saldo = BigDecimal.ZERO;

    Conta(long numero, Cliente cliente) {
        this.numero = numero;
        this.cliente = Objects.requireNonNull(cliente, "O cliente é obrigatório.");
    }

    public final long getNumero() {
        return numero;
    }

    public final Cliente getCliente() {
        return cliente;
    }

    public abstract String getTipo();

    public final synchronized BigDecimal getSaldo() {
        return saldo;
    }

    public final synchronized void depositar(BigDecimal valor) {
        validarValor(valor);
        saldo = saldo.add(valor);
    }

    public final synchronized void sacar(BigDecimal valor) {
        validarValor(valor);
        if (saldo.compareTo(valor) < 0) {
            throw new IllegalStateException("Saldo insuficiente.");
        }
        saldo = saldo.subtract(valor);
    }

    public final void imprimirExtrato() {
        System.out.printf(
                "%s | cliente: %s | conta: %d | saldo: R$ %s%n",
                getTipo(),
                cliente.nome(),
                numero,
                getSaldo().setScale(2, RoundingMode.UNNECESSARY).toPlainString());
    }

    static void validarValor(BigDecimal valor) {
        Objects.requireNonNull(valor, "O valor é obrigatório.");
        if (valor.signum() <= 0) {
            throw new IllegalArgumentException("O valor deve ser maior que zero.");
        }
        if (valor.stripTrailingZeros().scale() > 2) {
            throw new IllegalArgumentException("O valor não pode ter mais de duas casas decimais.");
        }
    }
}
