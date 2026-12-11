package Unidade4;

import java.util.Scanner;

public class Uni4Exe19 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		double x, y;
		String resultado = "";
		System.out.println("x =");
		x = scanner.nextDouble();
		System.out.println("y =");
		y = scanner.nextDouble();
		if (x == 0 && y == 0) {
			resultado = "Quadrante 0";
		} else if (x > 0 && y > 0) {
			resultado = "Quadrante 1";
		} else if (x > 0 && y < 0) {
			resultado = "Quadrante 2";
		} else if (x < 0 && y < 0) {
			resultado = "Quadrante 3";
		} else {
			if (x < 0 && y > 0) {
				resultado = "Quadrante 4";
			}
		}
		System.out.println(resultado);
		scanner.close();
	}
}
