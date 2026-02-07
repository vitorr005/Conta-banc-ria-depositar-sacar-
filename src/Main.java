import br.com.conta.ContaBancaria;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ContaBancaria conta = new ContaBancaria();

        System.out.println("Digite um valor para depósito:");
        double valor = scanner.nextDouble();

        conta.depositar(valor);

        System.out.println("Digite um valor para sacar: ");
        double saque = scanner.nextDouble();

        conta.saque(saque);

        System.out.println("Saldo atual: " + conta.getSaldo());


    }
}