package Unidade5;

import java.util.Scanner;

public class Uni5Exe17 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int inscricao, maiorInscricao = 0, menorInscricao = 0, qtdAtletas = 0;
		float altura, maiorAltura = 0, menorAltura = 0, somaDasAlturas = 0, media;

		System.out.println("N° de inscrição: ");
		inscricao = scanner.nextInt();

		while (inscricao != 0) {
			System.out.println("Altura: ");
			altura = scanner.nextFloat();

			if (qtdAtletas == 0) {
				maiorAltura = altura;
				maiorInscricao = inscricao;

				menorAltura = altura;
				menorInscricao = inscricao;
			}

			if (altura < menorAltura) {
				menorAltura = altura;
				menorInscricao = inscricao;
			}

			if (altura > maiorAltura) {
				maiorAltura = altura;
				maiorInscricao = inscricao;
			}

			somaDasAlturas += altura;
			qtdAtletas++;

			System.out.println("N° de inscrição: ");
			inscricao = scanner.nextInt();
		}
		if (qtdAtletas != 0) {
			media = somaDasAlturas / qtdAtletas;

			System.out.printf("O atleta mais baixo tem %.2fm o seu número de inscrição é %d%n", menorAltura,
					menorInscricao);
			System.out.printf("O atleta mais alto tem %.2fm o seu número de inscrição é %d%n", maiorAltura,
					maiorInscricao);
			System.out.printf("A altura média do grupo de atletas é: %.2f", media);
		} else {
			System.out.println("Nenhum atleta foi cadasrtrado.");
		}
		scanner.close();
	}

}
