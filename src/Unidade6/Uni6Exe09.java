package Unidade6;

import java.util.Scanner;

public class Uni6Exe09 {
	public Uni6Exe09() {
		Scanner scanner = new Scanner(System.in);
		int quantidadeEntrevistada = 30;
		int[] sexo = new int[quantidadeEntrevistada];
		int[] nota = new int[quantidadeEntrevistada];
		int[] idade = new int[quantidadeEntrevistada];
		lerDados(scanner, sexo, nota, idade);

		double mediaCinema = calcularMedia(nota);
		double mediaDosHomens = calcularMediaHomens(sexo, nota);
		int notaMulherJovem = notaMulherMaisJovem(sexo, nota, idade);
		int quantidadeMulheres = contarMulheres(sexo, nota, idade, mediaCinema);

		System.out.println("\nRESULTADO DA PESQUISA ");
		System.out.printf("Média geral do cinema: %.2f%n", mediaCinema);

		if (mediaDosHomens >= 0) {
			System.out.printf("Média das notas dos homens: %.2f%n", mediaDosHomens);
		} else {
			System.out.println("Não houve entrevistados homens.");
		}

		if (notaMulherJovem >= 0) {
			System.out.println("Nota da mulher mais jovem: " + notaMulherJovem);
		} else {
			System.out.println("Não houve entrevistadas mulheres.");
		}

		System.out.println("Mulheres com mais de 50 anos que deram nota acima da média: " + quantidadeMulheres);

		scanner.close();
	}

	private void lerDados(Scanner scanner, int[] sexo, int[] nota, int[] idade) {
		for (int i = 0; i < sexo.length; i++) {
			System.out.println("Entrevistado " + (i + 1));
			System.out.println("Digite o sexo (1 - Feminino / 2 - Masculino):");
			sexo[i] = scanner.nextInt();

			System.out.println("Digite a nota para o cinema (0 a 10):");
			nota[i] = scanner.nextInt();

			System.out.println("Digite a idade:");
			idade[i] = scanner.nextInt();
		}
	}

	private double calcularMedia(int[] nota) {
		int soma = 0;

		for (int i = 0; i < nota.length; i++) {
			soma += nota[i];
		}
		return (double) soma / nota.length;
	}

	private double calcularMediaHomens(int[] sexo, int[] nota) {
		int soma = 0;
		int quantidadeHomens = 0;

		for (int i = 0; i < sexo.length; i++) {
			if (sexo[i] == 2) {
				soma += nota[i];
				quantidadeHomens++;
			}
		}

		if (quantidadeHomens == 0) {
			return -1;
		}

		return (double) soma / quantidadeHomens;
	}

	private int notaMulherMaisJovem(int[] sexo, int[] nota, int[] idade) {
		int posicao = -1;

		for (int i = 0; i < sexo.length; i++) {
			if (sexo[i] == 1) {
				if (posicao == -1 || idade[i] < idade[posicao]) {
					posicao = i;
				}
			}
		}

		if (posicao == -1) {
			return -1;
		}
		return nota[posicao];
	}

	private int contarMulheres(int[] sexo, int[] nota, int[] idade, double mediaCinema) {
		int quantidade = 0;

		for (int i = 0; i < sexo.length; i++) {
			if (sexo[i] == 1 && idade[i] > 50 && nota[i] > mediaCinema) {
				quantidade++;
			}
		}
		return quantidade;
	}

	public static void main(String[] args) {
		new Uni6Exe09();
	}
}