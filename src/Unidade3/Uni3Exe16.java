package Unidade3;

import java.util.Scanner;

public class Uni3Exe16 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Valor total da compra:");
		int valorDaCompra = scanner.nextInt();
		System.out.println("Valor total dado pelo cliente:");
		int valorPago = scanner.nextInt();

		int troco = valorPago - valorDaCompra;

		int resto;
		int nota100 = troco / 100;
		resto = troco % 100;
		int nota10 = resto / 10;
		resto = resto % 10;
		int nota1 = resto / 1;
		int notasDeTroco = nota100 + nota10 + nota1;

		System.out.printf(
				"O número mínimo de notas de troco é: %d%nQuantidade de notas de 100 necessárias é: %d%nQuantidade de notas de 10 necessárias é: %d%nQuantidade de notas de 1 necessárias é: %d",
				notasDeTroco, nota100, nota10, nota1);

		scanner.close();
	}
}
