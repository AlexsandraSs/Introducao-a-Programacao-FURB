package Unidade5;

import java.util.Scanner;

public class Uni5Exe31 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int numero, divisor = 2;

		System.out.print("Informe um numero inteiro positivo: ");
		numero = scanner.nextInt();

		while (numero > 1) {
			if (numero % divisor == 0) {
				numero = numero / divisor;
				System.out.println(divisor);
			} else {
				divisor++;
			}
		}
		scanner.close();
	}

}
