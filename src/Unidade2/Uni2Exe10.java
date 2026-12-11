package Unidade2;

import java.util.Scanner;

/*Analise: o enunciado apresenta todos os elementos necessário para resolver o problema.
 *Entrada: tempoDeDuracaoEmSegundos
 *Processo: hora = tempoDeDuracaoEmSegundos / 3600, resto = tempoDeDuracaoEmSegundos % 3600, minuto = resto / 60, segundos = resto % 60
 *Saída: hora, minuto, segundos */
public class Uni2Exe10 {
	public static void main(String[] args){
		Scanner scanner = new Scanner(System.in);
		System.out.println("Digite o tempo de duração: ");
		int tempoDuracaoEmSegundos = scanner.nextInt();
		
		int hora = tempoDuracaoEmSegundos / 3600;
		int resto = tempoDuracaoEmSegundos % 3600;
		int minuto = resto / 60;
		int segundos = resto % 60;
		
		System.out.printf("%d:%d:%d", hora, minuto, segundos);
		
		scanner.close();
	}
}
