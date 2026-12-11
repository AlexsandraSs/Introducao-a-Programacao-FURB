package Unidade4;

import java.util.Scanner;

public class Uni4Exe13 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int carta1, carta2, carta3;
		String resultado = "";
		System.out.println("Informe a carta 1:");
		carta1 = scanner.nextInt();
		System.out.println("Informe a carta 2:");
		carta2 = scanner.nextInt();
		System.out.println("Informe a carta 3:");
		carta3 = scanner.nextInt();
		int quantidadeDeCartasBoas = 0;
		if (carta1 == 1 || carta1 == 2 || carta1 == 3) {
			quantidadeDeCartasBoas += 1;
		}
		if (carta2 == 1 || carta2 == 2 || carta2 == 3) {
			quantidadeDeCartasBoas = quantidadeDeCartasBoas + 1;
		}
		if (carta3 == 1 || carta3 == 2 || carta3 == 3) {
			quantidadeDeCartasBoas++;
		}
		if (quantidadeDeCartasBoas == 1) {
			resultado = "TRUCO";
		} else {
			if (quantidadeDeCartasBoas == 2) {
				resultado = "SEIS";
			} else {
				if (quantidadeDeCartasBoas == 3) {
					resultado = "NOVE";
				}
			}
		}
		System.out.println(resultado);
		scanner.close();
	}
}
