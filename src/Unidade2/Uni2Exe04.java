package Unidade2;

import java.util.Scanner;

/*Analise: O Enunciado apresenta os elementos necessários para solucionar o problema.
 *Entrada: notaA, notaB
 *Processo: mediaPonderada = ((notaA * 3.5)+ (notaB * 7.5))/11
 *Saida: mediaPonderada */
public class Uni2Exe04 {
	public static void main(String[] args){
		Scanner scanner = new Scanner(System.in);
		System.out.println("Digite a primeira nota: ");
		float notaA = scanner.nextFloat();
		System.out.println("Digite a segunda nota: ");
		float notaB = scanner.nextFloat();
		
		float mediaPonderada = ((notaA * 3.5f)+(notaB * 7.5f))/11;
		System.out.printf("A média ponderada é: %.2f", mediaPonderada);
		
		
		scanner.close();
	}
}
