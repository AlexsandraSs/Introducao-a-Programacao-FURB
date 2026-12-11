package Unidade2;

import java.util.Scanner;

/*Analise: o enunciado apresenta todos os elementos necessário para resolver o problema.
 * Entrada: valorEmDolares, valorCotacao 
 * Processo: reais = valorEmDolares * valorCotacao
 * Saída: reais */
public class Uni2Exe09 {
	public static void main(String[] args){
		Scanner scanner = new Scanner(System.in);
		System.out.println("Digite o valor entregue em dólares: ");
		double valorEmDolares = scanner.nextDouble();
		System.out.println("Digite o valor da cotação: ");
		double valorCotacao = scanner.nextDouble();
		
		double reais = valorEmDolares * valorCotacao;
		System.out.printf("Valor a ser retirado em reais: R$ %.2f", reais);
		
		scanner.close();
	}
}
