package Unidade5;

import java.util.Scanner;

public class Uni5Exe05 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int n;
		System.out.println("Informe o valor de n (maior que 2): ");
		n = scanner.nextInt();

		if (n <= 2) {
			System.out.println("Erro, o valor precisa ser maior que 2");
		} else {
			int termoBase = 8;
			for (int i = 1; i <= n; i++) {
				if (i > 1) {
					System.out.print(", ");
				}
				System.out.print(termoBase);

				if (i % 2 != 0) {
					termoBase += 2;
				} else {
					termoBase = (termoBase - 2) * 2;
				}
			}
		}
		System.out.println();
		scanner.close();
	}
}
