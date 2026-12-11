package Unidade2;

import java.util.Scanner;

/*Analise:O enunciado apresenta todos os elementos necessários para resolver o problema.
 * Entrada: comprimento, altura.
 * Processo: area = comprimento * altura, quantidadeDeAjulejos = area * 9, totalGasto = quantidadeDeajulejos * 12.50.
 * Saída: totalGasto */
public class Uni2Exe18 {
	public static void main(String[] args){
		Scanner scanner = new Scanner(System.in);
		System.out.println("Digite o comprimento em metros: ");
		double comprimento = scanner.nextDouble();
		System.out.println("Digite a altura em metros: ");
		double altura = scanner.nextDouble();
		
		double area = comprimento * altura;
		double quantidadeDeAjulejos = area * 9;
		double totalGasto = quantidadeDeAjulejos * 12.50;
		System.out.printf("O valor gasto coma compra de azulejos foi de: R$ %.2f", totalGasto);
		
		scanner.close();
	}
}
