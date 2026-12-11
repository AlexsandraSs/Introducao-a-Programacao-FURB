package Unidade6;

import java.util.Scanner;

public class Uni6Exe01 {
	public Uni6Exe01() {
		Scanner scanner = new Scanner(System.in);
		int[] vetor = new int[10];

		lerNumero(scanner, vetor);
		escreverEmOrdemInversa(vetor);
	}

	private static void lerNumero(Scanner scanner, int[] vetor) {
		for (int i = 0; i < 10; i++) {
			System.out.println("Digite o numero " + (i + 1));
			vetor[i] = scanner.nextInt();
		}
	}

	private static void escreverEmOrdemInversa(int[] vetor) {
		for (int i = vetor.length - 1; i >= 0; i--) {
			System.out.print(vetor[i] + " ");
		}
	}

	public static void main(String[] args) {
		new Uni6Exe01();
	}
}