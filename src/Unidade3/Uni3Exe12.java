package Unidade3;
import java.util.Scanner;

public class Uni3Exe12 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Nome: ");
		String nomeFuncionario = scanner.next();
		System.out.println("Quantidade de horas trabalhadas no mês: ");
		int horasTrabalhadasNoMes = scanner.nextInt();
		System.out.println("Número de dependentes: ");
		int dependentes = scanner.nextInt();
		
		double salarioTrabalho = horasTrabalhadasNoMes * 10;
		double salarioFamilia = dependentes * 60;
		double salarioBruto = salarioTrabalho + salarioFamilia;
		double descontos = (salarioTrabalho * 0.085)+(salarioTrabalho * 0.05);
		double salarioLiquido = (salarioTrabalho - descontos) + salarioFamilia;
		System.out.printf("O funcionário %s%npossui um salário bruto de R$%.2f %ne um salário líquido de R$%.2f", nomeFuncionario, salarioBruto, salarioLiquido);
		
		scanner.close();
	}
}
