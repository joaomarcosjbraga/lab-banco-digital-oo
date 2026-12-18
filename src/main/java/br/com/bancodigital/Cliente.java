package br.com.bancodigital;

import java.util.Objects;

public record Cliente(String nome) {
    public Cliente {
        Objects.requireNonNull(nome, "O nome do cliente é obrigatório.");
        if (nome.isBlank()) {
            throw new IllegalArgumentException("O nome do cliente não pode ficar em branco.");
        }
    }
}
