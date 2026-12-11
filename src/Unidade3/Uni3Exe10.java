package Unidade3;

import java.util.Scanner;

public class Uni3Exe10 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Cateto oposto: ");
		double catetoOposto = scanner.nextDouble();
		System.out.println("Cateto adjacente: ");
		double adjacente = scanner.nextDouble();

		double hipotenusaAoQuadrado = Math.sqrt(Math.pow(catetoOposto, 2) + Math.pow(adjacente, 2));
		System.out.printf("A hipotenusa é: %.2f", hipotenusaAoQuadrado);

		scanner.close();
	}
}
