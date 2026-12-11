package Unidade2;

import java.util.Scanner;
/*Analise: o enunciado apresenta todos os elementos necessários para resolver o problema.
 * Entrada: quantidadeDeLata, quantidadeDeGarrafa600ml, quantidadeDeGarrafa2l
 * Processo: litros = (quantidadeDeLata * 0.350f) + (quantidadeDeGarrafa600ml * 0.600f) + (quantidadeDeGarrafa2l * 2.0f)
 * Saida:litros */
public class Uni2Exe16 {
	public static void main(String[] args){
		Scanner scanner = new Scanner(System.in);
		System.out.println("Digite a quantidade comprada de Lata de 350ml: ");
		int quantidadeDeLata = scanner.nextInt();
		System.out.println("Digite a quantidade comprada de garrafa de 600ml: ");
		int quantidadeDeGarrafa600ml = scanner.nextInt();
		System.out.println("Digite a quantidade comprada de garrafa de 2L: ");
		int quantidadeDeGarrafa2l = scanner.nextInt();
		
		
		float litros = (quantidadeDeLata * 0.350f) + (quantidadeDeGarrafa600ml * 0.600f) + (quantidadeDeGarrafa2l * 2.0f);
		System.out.printf("A quantidade de litros adquiridos foi de: %.2f litros", litros);
		
		scanner.close();
	}
}