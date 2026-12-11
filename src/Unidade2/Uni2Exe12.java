package Unidade2;

import java.util.Scanner;

/*Analise: o enunciado apresenta todos os elementos necessários para resolver o problema.
 * Entrada: x1, y1, x2, y2
 * Processo: distancia = √[(x2 − x1)² + (y2 − y1)²]
 *Saída: distancia */
public class Uni2Exe12 {
	public static void main(String[] args){
		Scanner scanner = new Scanner(System.in);
		
		// le os dois pontos de P1
		double x1 = scanner.nextDouble();
		double y1 = scanner.nextDouble();
		
		// le os dois pontos de P2
		double x2 = scanner.nextDouble();
		double y2 = scanner.nextDouble();
		
		double distancia = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
		System.out.printf("A distância é: %.4f", distancia);
		
		scanner.close();
	}
}
