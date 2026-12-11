package Unidade4;

import java.util.Scanner;

public class Uni4Exe18 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int diaDoVencimento, diaDoPagamento, diasDeAtraso;
        float valorDaPrestacao;

        System.out.println("Informe o dia do vencimento: ");
        diaDoVencimento = scanner.nextInt();
        System.out.println("Informe o dia do pagamento: ");
        diaDoPagamento = scanner.nextInt();
        System.out.println("Informe o valor da prestação: ");
        valorDaPrestacao = scanner.nextFloat();

        diasDeAtraso = diaDoPagamento - diaDoVencimento;

        if (diaDoPagamento <= diaDoVencimento) {
            float desconto = valorDaPrestacao * 0.10f;
            System.out.printf("O pagamento está em dia. O valor da prestação = %.2f", valorDaPrestacao - desconto);
        } else if (diasDeAtraso > 0 && diasDeAtraso <= 5) {
            System.out.printf("O valor da prestação = %.2f", valorDaPrestacao);
        } else {
            if (diasDeAtraso > 5) {
                float multa = diasDeAtraso * 2;
                System.out.printf(
                        "O pagamento está atrasado. Multa de 2%% por dia de atraso. Valor da prestação = %.2f",
                        valorDaPrestacao + multa);
            }
        }
        scanner.close();
    }
}
