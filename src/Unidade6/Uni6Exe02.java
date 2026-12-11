package Unidade6;

import java.util.Scanner;

public class Uni6Exe02 {
	public Uni6Exe02() {
		Scanner scanner = new Scanner(System.in);
		double[] vetor = new double[12];

		lerValores(scanner, vetor);
		double media = calcularMediaDosValores(vetor);
		imprimirValoresMaioresQueAMedia(vetor, media);
	}

	private static void lerValores(Scanner scanner, double[] vetor) {
		for (int i = 0; i < 12; i++) {
			System.out.println("Digite o numero " + (i + 1));
			vetor[i] = scanner.nextDouble();
		}
	}

	private static double calcularMediaDosValores(double[] vetor) {
		double total = 0;
		int quantidade = 0;
		for (int i = 0; i < vetor.length; i++) {
			total += vetor[i];
			quantidade++;
		}
		return total / quantidade;
	}

	private static void imprimirValoresMaioresQueAMedia(double[] vetor, double media) {
		for (int i = 0; i < vetor.length; i++) {
			if (vetor[i] > media) {
				System.out.println(vetor[i]);
			}
		}
	}

	public static void main(String[] args) {
		new Uni6Exe02();
	}
}
