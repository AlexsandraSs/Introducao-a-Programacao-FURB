package Unidade6;

import java.util.Scanner;

public class Uni6Exe08 {
	public Uni6Exe08() {
		Scanner scanner = new Scanner(System.in);
		int n;
		System.out.println("Digite a quantidade de posições do vetor(Máximo 20): ");
		n = scanner.nextInt();

		while (n < 1 || n > 20) {
			System.out.println("Digite um valor entre 1 e 20:");
			n = scanner.nextInt();
		}

		double[] vetor = new double[n];
		lerVetor(scanner, vetor);
		informaFrequencia(vetor);
	}

	private void lerVetor(Scanner scanner, double[] vetor) {
		for (int i = 0; i < vetor.length; i++) {
			System.out.println("Digite o valor para a posição " + (i + 1) + ":");
			vetor[i] = scanner.nextDouble();
		}
	}

	private void informaFrequencia(double[] vetor) {
		System.out.println("\nVALOR\t\tFREQUÊNCIA");
		for (int i = 0; i < vetor.length; i++) {
			boolean repetido = false;

			for (int j = 0; j < i; j++) {
				if (vetor[i] == vetor[j]) {
					repetido = true;
				}
			}

			if (!repetido) {
				int frequencia = 0;
				for (int j = 0; j < vetor.length; j++) {
					if (vetor[i] == vetor[j]) {
						frequencia++;
					}
				}
				System.out.printf("%.2f\t\t%d%n", vetor[i], frequencia);
			}
		}
	}

	public static void main(String[] args) {
		new Uni6Exe08();
	}
}