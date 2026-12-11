package Unidade5;

import java.util.Scanner;

public class Uni5Exe32 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int p, n, coluna, dia = 1, espacos = 1;

		System.out.print("Informe o dia da semana em que o mes comeca (1 a 7): ");
		p = scanner.nextInt();

		System.out.print("Informe a quantidade de dias do mes: ");
		n = scanner.nextInt();

		System.out.println("D\tS\tT\tQ\tQ\tS\tS");
		while (espacos < p) {
			System.out.print("\t");
			espacos++;
		}

		coluna = p;

		while (dia <= n) {
			System.out.print(dia + "\t");
			if (coluna == 7) {
				System.out.println();
				coluna = 1;
			} else {
				coluna++;
			}
			dia++;
		}

		scanner.close();
	}
}
