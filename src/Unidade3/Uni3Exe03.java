package Unidade3;

import java.util.Scanner;

public class Uni3Exe03 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Preço do litro de gasolina: ");
		double valorDoLitro = scanner.nextDouble();

		System.out.println("Valor do pagamento: ");
		double valorDoPagamento = scanner.nextDouble();

		double litrosAdquiridos = valorDoPagamento / valorDoLitro;
		System.out.printf("O motorista conseguiu colocar: %.2f litros.", litrosAdquiridos);

		scanner.close();
	}
}
