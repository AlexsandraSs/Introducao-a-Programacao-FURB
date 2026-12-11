package Unidade3;

import java.util.Scanner;

public class Uni3Exe01 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Digite a largura: ");
		double largura = scanner.nextDouble();

		System.out.println("Digite o comprimento: ");
		double comprimento = scanner.nextDouble();

		double area = largura * comprimento;
		System.out.println("A área do terreno é: " + area);

		scanner.close();
	}
}
