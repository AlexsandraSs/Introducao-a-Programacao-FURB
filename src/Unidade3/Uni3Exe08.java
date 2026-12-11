package Unidade3;
import java.util.Scanner;

public class Uni3Exe08 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Valor em dólares recebido pelo cliente: ");
		int dolarRecebido = scanner.nextInt();
		System.out.println("Cotação do dólar hoje: ");
		double cotacaoDoDolar = scanner.nextDouble();
		
		double reais = dolarRecebido * cotacaoDoDolar;
		System.out.printf("O atendente deve devolver R$ %.2f para o cliente.", reais);
		
		scanner.close();
	}
}
