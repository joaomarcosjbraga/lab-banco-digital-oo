# Banco Digital

Projeto de demonstração de Programação Orientada a Objetos em Java 17. O banco permite abrir contas corrente e poupança, depositar, sacar e transferir valores entre contas da própria instituição.

## Conceitos aplicados

- **Abstração:** `Conta` define o comportamento comum das contas.
- **Encapsulamento:** saldo e coleção de contas são privados e alterados por operações validadas.
- **Herança:** `ContaCorrente` e `ContaPoupanca` estendem `Conta`.
- **Polimorfismo:** as contas compartilham a interface de `Conta` e informam seu tipo concreto.

Valores são representados por `BigDecimal`. Depósitos, saques e transferências exigem valores positivos com no máximo duas casas decimais; saques não podem exceder o saldo e transferências só aceitam contas registradas no mesmo banco.

## Executar

```bash
mvn test
mvn package
java -cp target/classes br.com.bancodigital.Main
```
