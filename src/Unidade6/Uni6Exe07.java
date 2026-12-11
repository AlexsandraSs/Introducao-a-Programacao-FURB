package Unidade6;

import java.util.Scanner;

public class Uni6Exe07 {
	public Uni6Exe07() {
		Scanner scanner = new Scanner(System.in);
		int n;
		System.out.println("Digite a quantidade de posições do vetor(Máximo 20): ");
		n = scanner.nextInt();

		while (n < 1 || n > 20) {
			System.out.println("Digite um valor entre 1 e 20:");
			n = scanner.nextInt();
		}

		int[] vetor = new int[n];
		preencherVetor(scanner, vetor);
		ordenarVetor(vetor);
		informarVetor(vetor);

		scanner.close();
	}

	private void preencherVetor(Scanner scanner, int[] vetor) {
		for (int i = 0; i < vetor.length; i++) {
			boolean existe;

			do {
				System.out.println("Digite um número inteiro:");
				int numero = scanner.nextInt();

				existe = false;

				for (int j = 0; j < i; j++) {
					if (vetor[j] == numero) {
						existe = true;
						System.out.println("Esse número já existe! digite outro.");
					}
				}

				if (!existe) {
					vetor[i] = numero;
				}

			} while (existe);
		}
	}

	private void ordenarVetor(int[] vetor) {
		for (int i = 0; i < vetor.length - 1; i++) {
			for (int j = 0; j < vetor.length - 1 - i; j++) {
				if (vetor[j] > vetor[j + 1]) {
					int auxiliar = vetor[j];
					vetor[j] = vetor[j + 1];
					vetor[j + 1] = auxiliar;
				}
			}
		}
	}

	private void informarVetor(int[] vetor) {
		System.out.println("Vetor ordenado: ");
		for (int i = 0; i < vetor.length; i++) {
			System.out.println("[" + vetor[i] + "]");
		}
		System.out.println();
	}

	public static void main(String[] args) {
		new Uni6Exe07();
	}
}