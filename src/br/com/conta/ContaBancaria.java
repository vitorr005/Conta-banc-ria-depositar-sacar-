package br.com.conta;

public class ContaBancaria {

    private double saldo = 1000;

    public void depositar(double valor) {
        if (valor <= 0) {
            return;
        }
        saldo += valor;
    }

    public double getSaldo() {
        return saldo;
    }

    public void saque (double saque){
        if (saque <= getSaldo()){
            saldo -= saque;
            return;
        } else {
        System.out.println("Valor insuficiente");
        }

    }

}