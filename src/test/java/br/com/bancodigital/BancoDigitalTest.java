package br.com.bancodigital;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class BancoDigitalTest {
    private final BancoDigital banco = new BancoDigital();
    private final Cliente cliente = new Cliente("Maria Oliveira");

    @Test
    void transfereEntreContasDoMesmoBanco() {
        Conta origem = banco.abrirContaCorrente(cliente);
        Conta destino = banco.abrirContaPoupanca(cliente);
        origem.depositar(new BigDecimal("100.00"));

        banco.transferir(origem, destino, new BigDecimal("35.25"));

        assertEquals(0, origem.getSaldo().compareTo(new BigDecimal("64.75")));
        assertEquals(0, destino.getSaldo().compareTo(new BigDecimal("35.25")));
    }

    @Test
    void rejeitaTransferenciaParaContaDeOutroBancoSemDebitarOrigem() {
        Conta origem = banco.abrirContaCorrente(cliente);
        Conta destinoExterno = new BancoDigital().abrirContaPoupanca(cliente);
        origem.depositar(new BigDecimal("50.00"));

        assertThrows(
                IllegalArgumentException.class,
                () -> banco.transferir(origem, destinoExterno, new BigDecimal("10.00")));

        assertEquals(0, origem.getSaldo().compareTo(new BigDecimal("50.00")));
    }

    @Test
    void impedeSaqueAcimaDoSaldo() {
        Conta conta = banco.abrirContaCorrente(cliente);
        conta.depositar(new BigDecimal("20.00"));

        assertThrows(IllegalStateException.class, () -> conta.sacar(new BigDecimal("20.01")));
        assertEquals(0, conta.getSaldo().compareTo(new BigDecimal("20.00")));
    }

    @Test
    void rejeitaValoresMonetariosInvalidos() {
        Conta conta = banco.abrirContaCorrente(cliente);

        assertThrows(IllegalArgumentException.class, () -> conta.depositar(BigDecimal.ZERO));
        assertThrows(
                IllegalArgumentException.class,
                () -> conta.depositar(new BigDecimal("1.001")));
    }
}
