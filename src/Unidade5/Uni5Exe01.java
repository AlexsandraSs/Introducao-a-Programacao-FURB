package Unidade5;

import java.util.Scanner;

public class Uni5Exe01 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		int valor;

		for (int i = 0; i < 20; i++) {
			System.out.println("Informe o valor: ");
			valor = scanner.nextInt();

			if (valor % 2 == 0) {
				System.out.println("Par");
			} else {
				System.out.println("Ímpar");
			}
		}
		scanner.close();
	}
}
