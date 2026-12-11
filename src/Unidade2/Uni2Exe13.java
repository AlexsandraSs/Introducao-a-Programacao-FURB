package Unidade2;

import java.util.Scanner;
/*Analise:O enunciado apresenta todos os elementos necessário para resolver o problema.
 *Entrada: distancia
 *Processo: minutos = distancia * 2
 *Saída: minutos */
public class Uni2Exe13 {
	public static void main(String[] args){
		Scanner scanner = new Scanner(System.in);
		System.out.println("Digite a distancia (em km)");
		int distancia = scanner.nextInt();
		
		int minutos = distancia * 2;
		System.out.printf("Leva em torno de %d minutos, para o carro Y alcançar o carro X.", minutos);
		
		scanner.close();
	}
}
