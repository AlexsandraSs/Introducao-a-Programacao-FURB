
package Unidade5;

import java.util.Scanner;

public class Uni5Exe28 {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		int voto, maiorVoto = 0, votosNenhumDeNos = 0, votosCPM22 = 0, votosSkank = 0, votosJotaQuest = 0,
				totalDeVotos = 0;

		double percentualNenhumDeNos, percentualCPM22, percentualSkank, percentualJotaQuest;

		String vencedor = "";

		char resposta = 'S';

		System.out.println("Escolha seu conjunto:");
		System.out.println("1 - Nenhum de Nós");
		System.out.println("2 - CPM22");
		System.out.println("3 - Skank");
		System.out.println("4 - Jota Quest");

		voto = scanner.nextInt();

		while (resposta == 'S') {

			switch (voto) {

			case 1:
				votosNenhumDeNos++;
				totalDeVotos++;
				break;

			case 2:
				votosCPM22++;
				totalDeVotos++;
				break;

			case 3:
				votosSkank++;
				totalDeVotos++;
				break;

			case 4:
				votosJotaQuest++;
				totalDeVotos++;
				break;

			default:
				System.out.println("Opção inválida! Tente novamente.");
				break;
			}

			System.out.println("Mais um voto: s (SIM) / n (NÃO)?");
			resposta = scanner.next().toUpperCase().charAt(0);

			if (resposta == 'S') {
				System.out.println("Escolha seu conjunto:");
				System.out.println("1 - Nenhum de Nós");
				System.out.println("2 - CPM22");
				System.out.println("3 - Skank");
				System.out.println("4 - Jota Quest");

				voto = scanner.nextInt();
			}
		}

		if (totalDeVotos > 0) {

			percentualNenhumDeNos = (double) votosNenhumDeNos / totalDeVotos * 100;
			percentualCPM22 = (double) votosCPM22 / totalDeVotos * 100;
			percentualSkank = (double) votosSkank / totalDeVotos * 100;
			percentualJotaQuest = (double) votosJotaQuest / totalDeVotos * 100;

			if (votosNenhumDeNos > maiorVoto) {
				maiorVoto = votosNenhumDeNos;
				vencedor = "Nenhum de Nós";
			}

			if (votosCPM22 > maiorVoto) {
				maiorVoto = votosCPM22;
				vencedor = "CPM22";
			}

			if (votosSkank > maiorVoto) {
				maiorVoto = votosSkank;
				vencedor = "Skank";
			}

			if (votosJotaQuest > maiorVoto) {
				maiorVoto = votosJotaQuest;
				vencedor = "Jota Quest";
			}

			System.out.println("Total de votos: " + totalDeVotos);
			System.out.println("Nenhum de Nós: " + percentualNenhumDeNos + "%");
			System.out.println("CPM22: " + percentualCPM22 + "%");
			System.out.println("Skank: " + percentualSkank + "%");
			System.out.println("Jota Quest: " + percentualJotaQuest + "%");
			System.out.println("O conjunto vencedor é: " + vencedor);
			System.out.println("Com: " + maiorVoto + " votos");

		} else {
			System.out.println("Nenhum voto foi registrado.");
		}

		scanner.close();
	}
}
