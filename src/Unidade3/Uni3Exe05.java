package Unidade3;

import java.util.Scanner;

public class Uni3Exe05 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("informe a quantidade de frangos que deseja marca: ");
		int totalParaMarca = scanner.nextInt();

		double UmaGalinha = 4.0 + (2 * 3.50);

		double totalGasto = totalParaMarca * UmaGalinha;
		System.out.printf("O gasto total para marcar %d é R$ %.1f", totalParaMarca, totalGasto);

		scanner.close();
	}
}
