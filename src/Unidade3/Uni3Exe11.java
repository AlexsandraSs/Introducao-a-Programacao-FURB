package Unidade3;

import java.util.Scanner;

public class Uni3Exe11 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Temperatura em °C: ");
		double temperaturaEmC = scanner.nextDouble();

		double valorEmF = temperaturaEmC * 1.8 + 32;
		System.out.printf("%.2f", valorEmF);

		scanner.close();
	}
}
