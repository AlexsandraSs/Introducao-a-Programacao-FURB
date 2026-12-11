package Unidade4;

import java.util.Scanner;

public class Uni4Exe24 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao, valor1 = 0, valor2 = 0, valor3 = 0, maiorValor = 0, menorValor = 0, valorMeio = 0;
        System.out.println("informe a opção escolhida: %nOpção 1: valores em ordem crescente "
                + "%nOpção 2: valores em ordem decrescente"
                + "%nOpção 3: valores de forma que o maior valor fique no meio");
        opcao = scanner.nextInt();
        valor1 = scanner.nextInt();
        valor2 = scanner.nextInt();
        valor3 = scanner.nextInt();
        if (valor1 > valor2 && valor1 > valor3) {
            maiorValor = valor1;
            if (valor2 > valor3) {
                valorMeio = valor2;
                menorValor = valor3;
            } else {
                valorMeio = valor3;
                menorValor = valor2;
            }
        } else if (valor2 > valor1 && valor2 > valor3) {
            maiorValor = valor2;
            if (valor1 > valor3) {
                valorMeio = valor1;
                menorValor = valor3;
            } else {
                valorMeio = valor3;
                menorValor = valor1;
            }
        } else {
            maiorValor = valor3;
            if (valor1 > valor2) {
                valorMeio = valor1;
                menorValor = valor2;
            } else {
                valorMeio = valor2;
                menorValor = valor1;
            }
        }

        switch (opcao) {
            case 1:
                System.out.println(menorValor + " " + valorMeio + " " + maiorValor);
                break;
            case 2:
                System.out.println(maiorValor + " " + valorMeio + " " + menorValor);
                break;
            case 3:
                System.out.println(valorMeio + " " + maiorValor + " " + menorValor);
                break;
            default:
                System.out.println("Opção invalida");
        }
        scanner.close();
    }
}
