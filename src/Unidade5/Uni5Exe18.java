package Unidade5;

import java.util.Scanner;

public class Uni5Exe18 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int canal = -1, nPessoas;
		double percentual4, percentual5, percentual9, percentual12, totalPessoas = 0, p4 = 0, p5 = 0, p9 = 0, p12 = 0;

		System.out.println("Digite o canal: ");
		canal = scanner.nextInt();
		while (canal != 0) {
			System.out.println("Digite o numero de pessoas que estão assistindo ao canal: ");
			nPessoas = scanner.nextInt();

			if (canal == 4) {
				p4 += nPessoas;
			}
			if (canal == 5) {
				p5 += nPessoas;
			}
			if (canal == 9) {
				p9 += nPessoas;
			}
			if (canal == 12) {
				p12 += nPessoas;
			}

			totalPessoas += nPessoas;
			System.out.println("Digite o canal: ");
			canal = scanner.nextInt();
		}

		if (totalPessoas > 0) {
			percentual4 = (p4 / totalPessoas) * 100.0;
			percentual5 = (p5 / totalPessoas) * 100.0;
			percentual9 = (p9 / totalPessoas) * 100.0;
			percentual12 = (p12 / totalPessoas) * 100.0;

			System.out.printf("Percentual de audiência do canal 4: %.0f%%%n", percentual4);
			System.out.printf("Percentual de audiência do canal 5: %.0f%%%n", percentual5);
			System.out.printf("Percentual de audiência do canal 9: %.0f%%%n", percentual9);
			System.out.printf("Percentual de audiência do canal 12: %.0f%%%n", percentual12);
		} else {
			System.out.println("Não foram registradas nenhuma audiencia.");
		}

		scanner.close();
	}
}
