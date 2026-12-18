package br.com.bancodigital;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class BancoDigital {
    private final List<Conta> contas = new ArrayList<>();
    private long proximoNumero = 1;

    public synchronized ContaCorrente abrirContaCorrente(Cliente cliente) {
        ContaCorrente conta = new ContaCorrente(proximoNumero++, cliente);
        contas.add(conta);
        return conta;
    }

    public synchronized ContaPoupanca abrirContaPoupanca(Cliente cliente) {
        ContaPoupanca conta = new ContaPoupanca(proximoNumero++, cliente);
        contas.add(conta);
        return conta;
    }

    public synchronized void transferir(Conta origem, Conta destino, BigDecimal valor) {
        Objects.requireNonNull(origem, "A conta de origem é obrigatória.");
        Objects.requireNonNull(destino, "A conta de destino é obrigatória.");
        Conta.validarValor(valor);

        if (!contas.contains(origem) || !contas.contains(destino)) {
            throw new IllegalArgumentException("As duas contas devem pertencer a este banco.");
        }

        origem.sacar(valor);
        destino.depositar(valor);
    }

    public synchronized List<Conta> getContas() {
        return List.copyOf(contas);
    }
}
