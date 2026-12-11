package Unidade5;

import java.util.Scanner;

public class Uni5Exe07 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		int n;
		float numero, maior, menor;
		System.out.println("Digite a quantidade de numeros n = ");
		n = scanner.nextInt();

		if (n <= 0) {
			System.out.println("Numero invalido quantidade tem que ser maior que 0");
		} else {
			System.out.println("Informe o numero 1:");
			numero = scanner.nextFloat();

			maior = numero;
			menor = numero;

			for (int i = 2; i <= n; i++) {
				System.out.println("Digite o numero " + i + ":");

				numero = scanner.nextFloat();

				if (numero > maior) {
					maior = numero;
				}

				if (numero < menor) {
					menor = numero;
				}
			}
			System.out.printf("Maior número: %.2f%nMenor número: %.2f", maior, menor);
		}
		scanner.close();
	}
}
