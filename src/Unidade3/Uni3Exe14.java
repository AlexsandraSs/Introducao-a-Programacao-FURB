package Unidade3;

import java.util.Scanner;

public class Uni3Exe14 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Distância: ");
		int distancia = scanner.nextInt();
		System.out.println("Tempo: ");
		double tempo = scanner.nextDouble();

		double velocidade = distancia / tempo;
		double quantidadeDeCombustivel = distancia / 12.0;
		System.out.printf("A velocidade média foi de %.2f km/h %ne a quantidade de combustível usado foi %.2f litros.",
				velocidade, quantidadeDeCombustivel);

		scanner.close();
	}
}
