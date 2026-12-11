package Unidade5;

import java.util.Scanner;

public class Uni5Exe29 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int valor, valorInicio, cedulas20 = 0, cedulas10 = 0, cedulas5 = 0, cedulas2 = 0, cedulas1 = 0;

		System.out.println("Informe o valor R$ ");
		valor = scanner.nextInt();

		valorInicio = valor;

		while (valor > 0) {

			if (valor >= 20) {
				valor = valor - 20;
				cedulas20++;
				continue;
			}

			if (valor >= 10) {
				valor = valor - 10;
				cedulas10++;
				continue;
			}

			if (valor >= 5) {
				valor = valor - 5;
				cedulas5++;
				continue;
			}

			if (valor >= 2) {
				valor = valor - 2;
				cedulas2++;
				continue;
			}

			if (valor >= 1) {
				valor = valor - 1;
				cedulas1++;
				continue;
			}
		}
		System.out.println("Valor solicitado: R$ " + valorInicio);
		System.out.println("Cedulas de 20: " + cedulas20);
		System.out.println("Cedulas de 10: " + cedulas10);
		System.out.println("Cedulas de 5: " + cedulas5);
		System.out.println("Cedulas de 2: " + cedulas2);
		System.out.println("Cedulas de 1: " + cedulas1);

		scanner.close();
	}
}
