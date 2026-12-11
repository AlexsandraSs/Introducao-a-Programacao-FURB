package Unidade2;

import java.util.Scanner;

/*Analise: o enunciado apresenta os dados nescessarios para resolver o problema.
 *Entrada: numeroDoFuncionario, horasTrabalhadas, valorPorHora.
 *Processo: salario = horasTrabalhadas * valorPorHora
 *Saida: numeroDoFuncionario, salario */
public class Uni2Exe06 {
	public static void main(String[] args){
		Scanner scanner = new Scanner(System.in);
		System.out.println("Digite o número do funcionário: ");
		int numeroDoFuncionario = scanner.nextInt();
		System.out.println("Digite o número de horas trabalhada: ");
		int horasTrabalhadas = scanner.nextInt();
		System.out.println("Digite o valor por hora trabalhada: ");
		double valorPorHora = scanner.nextDouble();
		
		double salario = horasTrabalhadas * valorPorHora;
		
		System.out.printf("Funcionário [%d]%nSalário a ser pago: R$ %.2f", numeroDoFuncionario, salario);
		
		
		scanner.close();
	}
}
