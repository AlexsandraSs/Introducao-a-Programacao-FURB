package Unidade2;

import java.util.Scanner;

/*Analise: o enunciado apresenta os elementos necessarios para resolver o problema.
 * Entrada: valorA, valorB, valorC, valorD
 * Processo: diferenca = (valorA * valorB) - (valorC * valorD)
 * Saida: diferenca */
public class Uni2Exe05 {
	public static void main(String[] args){
		Scanner scanner = new Scanner(System.in);
		System.out.println("Digite o valor de A: ");
		int valorA = scanner.nextInt();
		System.out.println("Digite o valor de B: ");
		int valorB = scanner.nextInt();
		System.out.println("Digite o valor de C: ");
		int valorC = scanner.nextInt();
		System.out.println("Digite o valor de D: ");
		int valorD = scanner.nextInt();
		
		int diferenca = (valorA * valorB) - (valorC * valorD);
		System.out.println("A diferença é: "+ diferenca);
		
		
		scanner.close();
	}
}