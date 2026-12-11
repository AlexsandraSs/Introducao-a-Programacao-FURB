package Unidade3;
import java.util.Scanner;

public class Uni3Exe07 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Quantidade de 350ml: ");
		int lata = scanner.nextInt();
		System.out.println("Quantidade de 600ml: ");
		int garrafa600ml = scanner.nextInt();
		System.out.println("Quantidade de 2L: ");
		int garrafa2L = scanner.nextInt();
		
		double totalDeLitros = (lata * 0.35)+(garrafa600ml * 0.60)+(garrafa2L * 2);
		System.out.printf("O cliente comprou ao total %.2f litros.", totalDeLitros);
		
		scanner.close();
	}
}
