package Unidade2;

import java.util.Scanner;

/*Analise:O enunciado apresenta todos os elementos necessário para resolver o problema.
 * Entrada: dobras
 * Processo: dobrasPorEixo = dobras / 2, dobrasBordas = 2 ^ dobrasPorEixo, totalDeQuadrados = dobrasBordas × (dobrasBordas + 1) × (2 × dobrasBordas + 1) / 6.
 * Saida: dobras, totalDeQuadrados*/
public class Uni2Exe20 {
	public static void main(String[] args){
		Scanner scanner = new Scanner(System.in);
		System.out.println("Digite o número de vezes que deseja dobra o papel: ");
		double dobras = scanner.nextDouble();
		double dobrasPorEixo = dobras / 2;
		
		double dobrasBordas = Math.pow(2.0, dobrasPorEixo);
		double totalDeQuadrados = (dobrasBordas * (dobrasBordas + 1.0) * (2.0 * dobrasBordas + 1.0))/ 6.0;
		System.out.printf("Após %.0f dobras, o número total de quadrados vistos é: %.0f%n", dobras, totalDeQuadrados);
		
		scanner.close();
	}
}
