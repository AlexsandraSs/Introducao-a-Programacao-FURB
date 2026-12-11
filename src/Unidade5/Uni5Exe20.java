package Unidade5;

import java.text.DecimalFormat;
import java.util.Scanner;

public class Uni5Exe20 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		DecimalFormat df = new DecimalFormat("0.0000000000");
		double kg, massa = 0, tempo = 0;

		System.out.println("Informe o Kg: ");
		kg = scanner.nextDouble();
		massa = kg * 1000;

		while (massa > 0.5) {
			massa /= 2;
			tempo += 50;
		}

		System.out.println("Massa inicial (Kg): " + kg);
		System.out.println("Massa final (kg): " + df.format((massa / 1000)));
		System.out.println("Tempo (Segundos): " + tempo);
		scanner.close();
	}
}
