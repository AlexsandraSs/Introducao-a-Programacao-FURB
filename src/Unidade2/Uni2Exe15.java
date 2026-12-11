package Unidade2;

import java.util.Scanner;

/*Analise:O enunciado apresenta todos os elementos necessários para resolver o problema.
 *Entrada: valor
 *Processo: notas100 = (int)(valor / 100), valor = valor % 100, notas50 = (int)(valor / 50), valor = valor % 50,
 *notas20 = (int)(valor / 20), valor = valor % 20, notas10 = (int)(valor / 10), valor = valor % 10, notas5 = (int)(valor / 5),
 *valor = valor % 5, notas2 = (int)(valor / 2), valor = valor % 2, moedas1 = (int)(valor / 1),valor = valor % 1,
 *moedas50 = (int)(valor / 0.50), valor = valor % 0.50f, moedas25 = (int)(valor / 0.25), valor = valor % 0.25f,
 *moedas10 = (int)(valor / 0.10), valor = valor % 0.10f, moedas5 = (int)(valor / 0.05), valor = valor % 0.05f, moedas01 = (int)(valor / 0.01);
 *
 *Saída:notas100, notas50, notas20, notas10, notas5, notas2, moedas1, moedas50, moedas25, moedas10, moedas5, moedas01 */
public class Uni2Exe15 {
	public static void main(String[] args){
		Scanner scanner = new Scanner(System.in);
		double valor;
		System.out.println("Digite o valor de entrada: ");
		valor = scanner.nextDouble();
		 
		int notas100 = (int)(valor / 100);
		valor = valor % 100;
		
		int notas50 = (int)(valor / 50);
		valor = valor % 50;
		
		int notas20 = (int)(valor / 20);
		valor = valor % 20;
		
		int notas10 = (int)(valor / 10);
		valor = valor % 10;
		
		int notas5 = (int)(valor / 5);
		valor = valor % 5;
		
		int notas2 = (int)(valor / 2);
		valor = valor % 2;
		
		int moedas1 = (int)(valor / 1);
		valor = valor % 1;
		
		int moedas50 = (int)(valor / 0.50);
		valor = valor % 0.50;
		
		int moedas25 = (int)(valor / 0.25);
		valor = valor % 0.25;
		
		int moedas10 = (int)(valor / 0.10);
		valor = valor % 0.10;
		
		int moedas5 = (int)(valor / 0.05);
		valor = valor % 0.05;
		
		int moedas01 = (int)(valor / 0.01);
		
		System.out.println("Notas: ");
		System.out.println(notas100 + " nota(s) de R$ 100,00");
		System.out.println(notas50 + " nota(s) de R$ 50,00");
		System.out.println(notas20 + " nota(s) de R$ 20,00");
		System.out.println(notas10 + " nota(s) de R$ 10,00");
		System.out.println(notas5 + " nota(s) de R$ 5,00");
		System.out.println(notas2 + " nota(s) de R$ 2,00");
		
		System.out.println("\nMoedas: ");
		System.out.println(moedas1 + " moeda(s) de R$ 1,00");
		System.out.println(moedas50 + " moeda(s) de R$ 0,50");
		System.out.println(moedas25 + " moeda(s) de R$ 0,25");
		System.out.println(moedas10 + " moeda(s) de R$ 0,10");
		System.out.println(moedas5 + " moeda(s) de R$ 0,05");
		System.out.println(moedas01 + " moeda(s) de R$ 0,01");
		
		scanner.close();
	}
}
