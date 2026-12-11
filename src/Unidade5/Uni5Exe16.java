package Unidade5;

import java.util.Scanner;

public class Uni5Exe16 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		float altura, somaAlturaMulheres = 0, somaTodasAlturas = 0, mediaTotal, mediaMulheres;
		int qtdDeMulheres = 0, qtdTotalDePessoas = 0;
		char genero;
		System.out.println("Digite a altura: (ou 0 para sair)");
		altura = scanner.nextFloat();

		while (altura != 0) {
			System.out.println("Digite o genero (M/F/O)");
			genero = scanner.next().toUpperCase().charAt(0);

			somaTodasAlturas += altura;
			qtdTotalDePessoas++;

			if (genero == 'F' || genero == 'f') {
				somaAlturaMulheres += altura;
				qtdDeMulheres++;
			}

			System.out.println("Digite a altura: (ou 0 para sair)");
			altura = scanner.nextFloat();

		}

		if (qtdTotalDePessoas > 0) {
			mediaTotal = somaTodasAlturas / qtdTotalDePessoas;
			System.out.printf("A média da altura das mulheres é: %.2f", mediaTotal);
		} else {
			System.out.println("nenhuma altura foi registrada!");
		}

		if (qtdDeMulheres > 0) {
			mediaMulheres = somaAlturaMulheres / qtdDeMulheres;
			System.out.printf("A média da altura do grupo é: %.2f", mediaMulheres);
		} else {
			System.out.println("Nenhuma mulher foi registrada");
		}

		scanner.close();
	}
}
