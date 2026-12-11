package Unidade5;

import java.util.Scanner;

public class Uni5Exe25 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int pontosDireita = 0, pontosEsquerda = 0;
		char ponto;

		while (!(pontosDireita >= 21 && pontosDireita - pontosEsquerda >= 2)
				|| (pontosEsquerda >= 21 && pontosEsquerda - pontosDireita >= 2)) {
			System.out.println("Digite o ponto (D/E) ");
			ponto = scanner.next().toUpperCase().charAt(0);

			if (ponto == 'D') {
				pontosDireita++;
			} else if (ponto == 'E') {
				pontosEsquerda++;
			}

		}

		if (pontosDireita > pontosEsquerda) {
			System.out.println("O jogador da direita venceu!");
		} else {
			System.out.println("O jogador da esquerda venceu!");
		}

		scanner.close();
	}
}
