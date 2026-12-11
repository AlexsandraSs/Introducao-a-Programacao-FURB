package Unidade6;

import java.util.Scanner;

public class Uni6Exe06 {

	public Uni6Exe06() {
		Scanner scanner = new Scanner(System.in);
		int n;
		double valor;
		System.out.println("Digite um numero inteiro para criar o tamanho do vetor: ");
		n = scanner.nextInt();
		double[] vetor = new double[n];

		lerVetor(scanner, vetor);
		System.out.println("Digite um numero real: ");
		valor = scanner.nextDouble();

		if (verificarValor(vetor, valor)) {
			System.out.println("O valor " + valor + " foi encontrado no vetor.");
		} else {
			System.out.println("O valor " + valor + " não foi encontrado no vetor.");
		}

		scanner.close();
	}

	private void lerVetor(Scanner scanner, double[] vetor) {
		for (int i = 0; i < vetor.length; i++) {
			System.out.println("informe o valor " + (i + 1) + " real para preencher o vetor");
			vetor[i] = scanner.nextDouble();
		}
	}

	private static boolean verificarValor(double[] vetor, double valor) {
		for (int i = 0; i < vetor.length; i++) {
			if (vetor[i] == valor) {
				return true;
			}
		}
		return false;
	}

	public static void main(String[] args) {
		new Uni6Exe06();
	}

}
