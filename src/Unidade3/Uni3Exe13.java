package Unidade3;

import java.util.Scanner;

public class Uni3Exe13 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Informe a altura: ");
		double altura = scanner.nextDouble();
		System.out.println("Informe o comprimento: ");
		double comprimento = scanner.nextDouble();

		double areaDaParede = altura * comprimento;
		double quantidadeDeAzuleijos = areaDaParede * 9;

		double valorTotalGasto = quantidadeDeAzuleijos * 12.50;
		System.out.printf("O valor final é R$%.2f", valorTotalGasto);

		scanner.close();
	}
}
