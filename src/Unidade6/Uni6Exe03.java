package Unidade6;

import java.util.Scanner;

public class Uni6Exe03 {
	public Uni6Exe03() {
		Scanner scanner = new Scanner(System.in);
		int tamanho = 12;
		double[] vetor = new double[tamanho];
		lerNumero(scanner, vetor);
		ajustarValores(vetor);
		imprimirVetorAtualizado(vetor);

		scanner.close();
	}

	private void lerNumero(Scanner scanner, double[] vetor) {
		for (int i = 0; i < vetor.length; i++) {
			System.out.println("Digite um numero real");
			vetor[i] = scanner.nextDouble();
		}
	}

	private void ajustarValores(double[] vetor) {
		for (int i = 0; i < vetor.length; i++) {
			if ((i + 1) % 2 != 0) {
				vetor[i] = vetor[i] * 1.05;
			} else {
				vetor[i] = vetor[i] * 1.02;
			}

		}

	}

	private void imprimirVetorAtualizado(double[] vetor) {
		for (int i = 0; i < vetor.length; i++) {
			if (i < vetor.length - 1) {
				System.out.print(vetor[i] + ",");
			} else {
				System.out.print(vetor[i]);
			}
		}
	}

	public static void main(String[] args) {
		new Uni6Exe03();
	}
}
