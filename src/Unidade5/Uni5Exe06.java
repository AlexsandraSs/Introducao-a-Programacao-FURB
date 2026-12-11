package Unidade5;

import java.util.Scanner;

public class Uni5Exe06 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		float altura, media, soma = 0;

		for (int i = 1; i <= 20; i++) {
			System.out.println("Altura da pessoa " + i + ": ");
			altura = scanner.nextFloat();

			soma += altura;
		}
		media = soma / 20;
		System.out.printf("A média das alturas é: %.2f%n", media);

		scanner.close();
	}
}
