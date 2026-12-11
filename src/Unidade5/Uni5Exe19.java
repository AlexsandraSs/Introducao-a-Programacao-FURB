package Unidade5;

import java.util.Scanner;

public class Uni5Exe19 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		double valorDaCompra = -1, valorApagar, valorTotalDia = 0;

		while (valorDaCompra != 0) {
			System.out.println("Valor da compra: ");
			valorDaCompra = scanner.nextDouble();

			if (valorDaCompra == 0) {
				break;
			}
			if (valorDaCompra > 500) {
				// desconto de 20%
				valorApagar = valorDaCompra - (valorDaCompra * (20.0 / 100.0));
			} else {
				valorApagar = valorDaCompra - (valorDaCompra * (15.0 / 100.0));
			}

			System.out.printf("Valor a pagar: R$ %.2f%n", valorApagar);
			valorTotalDia += valorApagar;

		}

		System.out.printf("O valor total recebido foi de R$ %.2f", valorTotalDia);
		scanner.close();
	}
}
