package Unidade2;

import java.util.Scanner;

/*Analise: O enunciado apresenta todos os elementos necessários para resolver o problema, 
 * (Obs:O nome do vendedor é informado, mas não é utilizado no processo nem na saída, tornando-se uma informação que não interfere no cálculo.).
 * Entrada: nomeDoVendedor, salarioFixo, totalDeVendas.
 * Processo: salarioTotal = (TotalDeVendas * 0.15) + salarioFixo
 * Saida:salarioTotal */
public class Uni2Exe07 {
	public static void main(String[] args){
		Scanner scanner = new Scanner(System.in);
		System.out.println("Digite o nome do vendedor: ");
		String nomeDoVendedor = scanner.nextLine();
		System.out.println("Digite o salario fixo: ");
		double salarioFixo = scanner.nextDouble();
		System.out.println("Digite o total de vendas efetuadas por ele(a) no mês: (Obs: Em dinheiro)");
		double totalDeVendas = scanner.nextDouble();
		
		double salarioTotal = (totalDeVendas * 0.15) + salarioFixo;
		System.out.printf("Total a receber: R$ %.2f", salarioTotal);
		
		scanner.close();
	}
}
