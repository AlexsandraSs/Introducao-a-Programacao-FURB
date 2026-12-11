package Unidade5;

import java.util.Scanner;

public class Uni5Exe08 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int n, menorNegativo = 0, somaPositivo = 0, contPositivo = 0;
		boolean temNegativo = false;

		System.out.println("Digite a quantidade de numero n = ");
		n = scanner.nextInt();

		for (int i = 1; i <= n; i++) {
			System.out.println("Digite o numero " + i + ":");
			int numero = scanner.nextInt();

			if (numero < 0) {
				if (!temNegativo) {
					menorNegativo = numero;
					temNegativo = true;
				} else if (numero < menorNegativo) {
					menorNegativo = numero;
				}
			}

			if (numero > 0) {
				somaPositivo += numero;
				contPositivo++;
			}

		}
		System.out.println("Menor valor negativo: " + menorNegativo);

		if (contPositivo > 0) {
			double media = (double) somaPositivo / contPositivo;
			System.out.println("Média dos números positivos: " + media);
		}

		scanner.close();
	}
}
