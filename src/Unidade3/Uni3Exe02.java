package Unidade3;

import java.util.Scanner;

public class Uni3Exe02 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Digite o valor do sapato: ");
		double valorDoSapato = scanner.nextDouble();

		double desconto = valorDoSapato * 0.12;
		double valorTotal = valorDoSapato - desconto;
		System.out.printf("O valor do desconto é de R$ %.2f%nO preço do par de sapatos com desconto é R$ %.2f",
				desconto, valorTotal);

		scanner.close();
	}
}
