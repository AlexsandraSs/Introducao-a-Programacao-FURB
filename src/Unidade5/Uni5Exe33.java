package Unidade5;

import java.util.Scanner;

public class Uni5Exe33 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int voto, totalVotos, candidato1 = 0, candidato2 = 0, candidato3 = 0, candidato4 = 0, votosNulos = 0,
				votosBrancos = 0;
		double percentualNulos, percentualBrancos;

		do {
			System.out.println("Informe o codigo do voto (0 para encerrar): ");
			voto = scanner.nextInt();
			if (voto != 0) {
				switch (voto) {
				case 1:
					candidato1++;
					break;

				case 2:
					candidato2++;
					break;

				case 3:
					candidato3++;
					break;

				case 4:
					candidato4++;
					break;

				case 5:
					votosNulos++;
					break;

				case 6:
					votosBrancos++;
					break;

				default:
					System.out.println("Opção incorreta");
					break;

				}
			}

		} while (voto != 0);

		totalVotos = candidato1 + candidato2 + candidato3 + candidato4 + votosNulos + votosBrancos;

		if (totalVotos > 0) {
			percentualNulos = (double) votosNulos / totalVotos * 100;
			percentualBrancos = (double) votosBrancos / totalVotos * 100;
		} else {
			percentualNulos = 0;
			percentualBrancos = 0;
		}

		System.out.println("Votos do candidato 1: " + candidato1);
		System.out.println("Votos do candidato 2: " + candidato2);
		System.out.println("Votos do candidato 3: " + candidato3);
		System.out.println("Votos do candidato 4: " + candidato4);
		System.out.println("Votos nulos: " + votosNulos);
		System.out.println("Votos em branco: " + votosBrancos);
		System.out.printf("Percentual de votos nulos: %.2f %%%n", percentualNulos);
		System.out.printf("Percentual de votos em branco: %.2f %%%n", percentualBrancos);

		scanner.close();
	}
}
