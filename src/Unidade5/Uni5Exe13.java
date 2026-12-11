package Unidade5;

import java.util.Scanner;

public class Uni5Exe13 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		int numReabastecimento;
		float quilometragem, media, combustivel, totalKm = 0, totalLitros = 0;
		System.out.println("Digite o numero total de reabastecimento: ");
		numReabastecimento = scanner.nextInt();

		for (int i = 1; i <= numReabastecimento; i++) {
			System.out.println("Quilometragem: ");
			quilometragem = scanner.nextFloat();
			System.out.println("Combustivel: ");
			combustivel = scanner.nextFloat();

			System.out.println("Parada " + i + ": " + quilometragem / combustivel + " km por litro");
			totalKm += quilometragem;
			totalLitros += combustivel;
		}
		media = totalKm / totalLitros;
		System.out.printf("Quilometragem média obtida por litro: %.2f", media);
		scanner.close();
	}
}
