package Unidade6;

import java.util.Scanner;

public class Uni6Exe04 {

	public Uni6Exe04() {
		Scanner scanner = new Scanner(System.in);
		int tamanho = 10;
		int[] vetor1 = new int[tamanho];
		int[] vetor2 = new int[tamanho];
		int[] vetor3 = new int[tamanho];
		LerValores(scanner, vetor1, vetor2);
		somaVetores(vetor1, vetor2, vetor3);
		imprimirVetores(vetor1, vetor2, vetor3);

		scanner.close();
	}

	private void LerValores(Scanner scanner, int[] vetor1, int[] vetor2) {
		for (int i = 0; i < vetor1.length; i++) {
			System.out.println("Informe o valor " + (i + 1) + " do vetor 1");
			vetor1[i] = scanner.nextInt();
		}
		for (int i = 0; i < vetor1.length; i++) {
			System.out.println("Informe o valor " + (i + 1) + " do vetor 2");
			vetor2[i] = scanner.nextInt();
		}

	}

	private void somaVetores(int[] vetor1, int[] vetor2, int[] vetor3) {
		for (int i = 0; i < vetor3.length; i++) {
			vetor3[i] = vetor1[i] + vetor2[i];
		}
	}

	private void imprimirVetores(int[] vetor1, int[] vetor2, int[] vetor3) {

		System.out.println("Vetor 1:");
		for (int i = 0; i < vetor1.length; i++) {
			if (i < vetor1.length - 1) {
				System.out.print(vetor1[i] + ",");
			} else {
				System.out.print(vetor1[i]);
			}
		}

		System.out.println();
		System.out.println("Vetor 2:");
		for (int j = 0; j < vetor2.length; j++) {
			if (j < vetor2.length - 1) {
				System.out.print(vetor2[j] + ",");
			} else {
				System.out.print(vetor2[j]);
			}
		}

		System.out.println();
		System.out.println("Vetor 3:");
		for (int k = 0; k < vetor3.length; k++) {
			if (k < vetor3.length - 1) {
				System.out.print(vetor3[k] + ",");
			} else {
				System.out.print(vetor3[k]);
			}
		}
	}

	public static void main(String[] args) {
		new Uni6Exe04();
	}

}
