package Unidade2;

import java.util.Scanner;

/*analise:o enunciado apresenta todos os elementos necessário para resolver o problema (obs: codigo da peça 1 e codigo da peça 2 são informações inativas, não participam nem do cálculo nem da saída.)
 *Entrada: codigoPeca1, quantidadeDePecas1, valorUnitarioPeca1,codigoPeca2, quantidadeDePecas2, valorUnitarioPeca2.
 *Processo: valorTotal = (quantidadeDePecas1 * valorUnitariopeca1) + (quantidadeDePecas2 * valorUnitarioPeca2)
 *Saída: valorTotal*/
public class Uni2Exe08 {
	public  static void main(String[] args){
		Scanner scanner = new Scanner(System.in);
		System.out.println("Digite o codigo da peça 1:");
		int codigoPeca1 = scanner.nextInt();
		System.out.println("Digite a quantidade de peças 1:");
		int quantidadeDePecas1 = scanner.nextInt();
		System.out.println("Digite o valor unitario da peça 1:");
		double valorUnitarioPeca1 = scanner.nextDouble();
		System.out.println("Digite o codigo da peça 2:");
		int codigoPeca2 = scanner.nextInt();
		System.out.println("Digite a quantidade de peças 2:");
		int quantidadeDePecas2 = scanner.nextInt();
		System.out.println("Digite o valor unitario da peça 2:");
		double valorUnitarioPeca2 = scanner.nextDouble();
		
		double valorTotal = (quantidadeDePecas1 * valorUnitarioPeca1) + (quantidadeDePecas2 * valorUnitarioPeca2);
		System.out.printf("Valor total a ser pago: R$ %.2f", valorTotal);
		
		scanner.close();
	}
}
