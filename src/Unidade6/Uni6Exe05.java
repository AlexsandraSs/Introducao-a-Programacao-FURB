
package Unidade6;

import java.util.Scanner;

public class Uni6Exe05 {

	public Uni6Exe05() {

		int tamanho = 5;

		String[] respostasRapaz = new String[tamanho];

		String[] respostasMoca = new String[tamanho];

		Scanner scanner = new Scanner(System.in);

		lerRespostas(scanner, respostasRapaz, "rapaz");

		lerRespostas(scanner, respostasMoca, "moça");

		int afinidade = calcularAfinidade(respostasRapaz, respostasMoca);

		if (afinidade == 15) {
			System.out.println("Casem!");
		} else if (afinidade >= 10 && afinidade <= 14) {
			System.out.println("Vocês têm muita coisa em comum!");
		} else if (afinidade >= 5 && afinidade <= 9) {
			System.out.println("Talvez não dê certo :(");
		} else if (afinidade >= 0 && afinidade <= 4) {
			System.out.println("Vale um encontro.");
		} else if (afinidade >= -9 && afinidade <= -1) {
			System.out.println("Melhor não perder tempo");
		} else if (afinidade == -10) {
			System.out.println("Vocês se odeiam!");
		}

		scanner.close();
	}

	public static void lerRespostas(Scanner scanner, String[] respostas, String nome) {

		System.out.println("Respostas " + nome);

		for (int i = 0; i < respostas.length; i++) {

			System.out.println("Digite a resposta " + (i + 1) + " (SIM, NÃO ou IND):");

			respostas[i] = scanner.nextLine().toUpperCase();
		}
	}

	public static int calcularAfinidade(String[] rapaz, String[] moca) {

		int afinidade = 0;

		for (int i = 0; i < rapaz.length; i++) {

			if (rapaz[i].equals(moca[i])) {
				afinidade += 3;
			} else if (rapaz[i].equals("IND") || moca[i].equals("IND")) {
				afinidade += 1;
			} else {
				afinidade -= 2;
			}
		}

		return afinidade;
	}

	public static void main(String[] args) {

		new Uni6Exe05();
	}
}
