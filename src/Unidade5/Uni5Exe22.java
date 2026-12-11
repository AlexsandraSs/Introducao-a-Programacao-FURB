package Unidade5;

public class Uni5Exe22 {
	public static void main(String[] args) {
		double salarioInicial = 2000.00, anoSeguinteAumento = salarioInicial + (salarioInicial * 1.5), salarioAtual = 0;
		int ano = 1997;

		while (ano < 2024) {
			salarioAtual = anoSeguinteAumento * 2;
			ano++;
		}
		System.out.println("Salario atual R$ " + salarioAtual);
	}

}
