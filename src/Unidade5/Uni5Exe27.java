package Unidade5;

import java.util.Scanner;

public class Uni5Exe27 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		int diaDoMes, producaoManha, producaoTarde, resposta = 1, producaoTotal = 0, maiorProducao = 0,
				diaMaiorProducao = 0;
		double pagamento;
		String turnoMaiorProducao = "";

		while (resposta == 1) {
			System.out.println("Digite o dia do mês: ");
			diaDoMes = scanner.nextInt();
			while (diaDoMes < 1 || diaDoMes > 30) {
				System.out.println("Dia invalido informe o dia novamente!");
				diaDoMes = scanner.nextInt();
			}
			System.out.println("Digite quantas peças foram produzidas pela manhã: ");
			producaoManha = scanner.nextInt();
			System.out.println("Digite quantas peças foram produzidas pela tarde: ");
			producaoTarde = scanner.nextInt();

			producaoTotal = producaoManha + producaoTarde;

			if (diaDoMes <= 15) {
				if (producaoTotal > 100 && producaoManha >= 30 && producaoTarde >= 30) {
					pagamento = producaoTotal * 0.80;
				} else {
					pagamento = producaoTotal * 0.50;
				}
			} else {
				pagamento = producaoManha * 0.40;
				pagamento += producaoTarde * 0.30;
			}
			System.out.println("Valor recebido: R$ " + pagamento);

			if (producaoManha > maiorProducao) {
				maiorProducao = producaoManha;
				diaMaiorProducao = diaDoMes;
				turnoMaiorProducao = "Manhã";
			}

			if (producaoTarde > maiorProducao) {
				maiorProducao = producaoTarde;
				diaMaiorProducao = diaDoMes;
				turnoMaiorProducao = "Tarde";
			}

			System.out.println("Deseja cadastrar outro funcionário? (1 - Sim / 2 - Não)");
			resposta = scanner.nextInt();
		}
		System.out.println("A maior quantidade produzida: " + maiorProducao + " peças");
		System.out.println("Dia: " + diaMaiorProducao);
		System.out.println("Turno: " + turnoMaiorProducao);

		scanner.close();
	}
}
