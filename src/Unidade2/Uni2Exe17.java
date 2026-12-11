package Unidade2;

import java.util.Scanner;

/*Analise:O enunciado apresenta todos os elementos necessários para resolver o problema.
 * Entrada: nomeDoFuncionario, horasTrabalhadas, quantidadeDeDependentes
 * Processo: salarioTrabalho = horasTrabalhadas * 10, salarioFamilia = quantidadeDeDependentes * 60,
 * descontos = (salarioTrabalho * 8.5) + (salarioTrabalho * 0.5), salarioBruto = salarioTrabalho + salarioFamilia,
 * salarioLiquido = salarioBruto + descontos.
 * 
 * Saida: nomeDoFuncionario, salarioBruto, salarioLiquido */

public class Uni2Exe17 {
	public static void main(String[] args){
		Scanner scanner = new Scanner(System.in);
		System.out.println("Digite o nome do funcionário: ");
		String nomeDoFuncionario = scanner.next();
		System.out.println("Digite a quantidade de horas trabalhadas mensalmente: ");
		double horasTrabalhadas = scanner.nextDouble();
		System.out.println("Digite o numero de dependenstes: ");
		int quantidadeDeDependentes = scanner.nextInt();
		
		double salarioTrabalho = horasTrabalhadas * 10;
		double salarioFamilia = quantidadeDeDependentes * 60;
		double descontos = (salarioTrabalho * 0.085) + (salarioTrabalho * 0.05);
		double salarioBruto = salarioTrabalho + salarioFamilia;
		double salarioLiquido = salarioBruto - descontos;
		
		System.out.printf("Funcionário: %s%nSalário bruto: R$ %.2f%nSalário liquido: R$ %.2f", nomeDoFuncionario, salarioBruto, salarioLiquido);
		
		scanner.close();
	}
}
