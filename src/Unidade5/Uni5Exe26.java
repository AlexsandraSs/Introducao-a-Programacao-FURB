package Unidade5;

import java.util.Scanner;

public class Uni5Exe26 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		double valorMaximo, pedagio, distancia;
		int totalTrechos = 0, pedagiosAcimaLimite = 0, trechosLongosAceitos = 0;

		System.out.println("Digite o valor maximo que o motorista aceita pagar: ");
		valorMaximo = scanner.nextDouble();

		System.out.println("Digite o valor do primeiro pedagio: ");
		pedagio = scanner.nextDouble();

		while (pedagio >= 0) {
			System.out.println("Digite a Distancia: ");
			distancia = scanner.nextDouble();
			totalTrechos++;

			if (pedagio > valorMaximo) {
				pedagiosAcimaLimite++;
			}

			if (distancia > 150 && pedagio <= valorMaximo) {
				trechosLongosAceitos++;
			}

			System.out.println("Digite o valor do pedagio: ");
			pedagio = scanner.nextDouble();
		}
		System.out.println("Pedágios acima do limite: " + pedagiosAcimaLimite);
		System.out.println("Total de trechos: " + totalTrechos);
		System.out.println("Trechos longos com pedágio aceito: " + trechosLongosAceitos);

		scanner.close();
	}
}
