package Unidade3;

import java.util.Scanner;

public class Uni3Exe09 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Informe o raio: ");
		double raio = scanner.nextDouble();
		System.out.println("Informe a Altura : ");
		double altura = scanner.nextDouble();

		double volume = Math.PI * Math.pow(raio, 2) * altura;
		System.out.printf("O volume da lata de óleo é:%n%.2f", volume);

		scanner.close();
	}
}
