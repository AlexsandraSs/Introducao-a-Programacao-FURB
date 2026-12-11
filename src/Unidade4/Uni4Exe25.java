package Unidade4;

import java.util.Scanner;

public class Uni4Exe25 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao, valor1, valor2, soma, diferenca, produto, divisao;
        System.out.println("informe o valor 1:");
        valor1 = scanner.nextInt();
        System.out.println("informe o valor 2:");
        valor2 = scanner.nextInt();

        System.out.printf("Escolha uma opção: " +
                "%n1 - Soma de dois números." +
                "%n2 - Diferença entre dois números." +
                "%n3 - Produto entre dois números." +
                "%n4 - Divisão entre dois números (o denominador não pode ser zero).%n");

        opcao = scanner.nextInt();

        switch (opcao) {
            case 1:
                soma = valor1 + valor2;
                System.out.println("A soma é = " + soma);
                break;
            case 2:
                diferenca = valor1 - valor2;
                System.out.println("A diferença é = " + diferenca);
                break;
            case 3:
                produto = valor1 * valor2;
                System.out.println("O produto é = " + produto);
                break;
            case 4:
                if (valor2 == 0) {
                    System.out.println("Não se pode fazer divisão por zero, tentativa invalida");
                } else {
                    divisao = valor1 / valor2;
                    System.out.println("A divisão é = " + divisao);
                }
                break;
            default:
                System.out.println("Opção invalida");
        }
        scanner.close();
    }
}
