package Unidade4;

import java.util.Scanner;

public class Uni4Exe17 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        float rendaAnual, impostoASerPago, rendaLiquida, percentualDeDesconto, desconto;
        int dependentes;
        System.out.println("Informe o rendimento anual: ");
        rendaAnual = scanner.nextFloat();
        System.out.println("Informe o numero de dependentes: ");
        dependentes = scanner.nextInt();

        percentualDeDesconto = dependentes * 0.02f;
        desconto = rendaAnual * percentualDeDesconto;
        rendaLiquida = rendaAnual - desconto;

        if (rendaLiquida <= 2000.0) {
            System.out.println("Insento de imposto");
        } else if (rendaLiquida > 2000.0 && rendaLiquida < 5000.0) {
            impostoASerPago = rendaLiquida * 0.05f;
            System.out.printf("O imposto é de 5%%: %.2f", impostoASerPago);
        } else if (rendaLiquida >= 5000.0 && rendaLiquida <= 10000.0) {
            impostoASerPago = rendaLiquida * 0.10f;
            System.out.printf("O imposto é de 10%%: %.2f", impostoASerPago);
        } else {
            if (rendaLiquida > 10000.0) {
                impostoASerPago = rendaLiquida * 0.15f;
                System.out.printf("O imposto é de 15%%: %.2f", impostoASerPago);
            }
        }
        scanner.close();
    }
}
