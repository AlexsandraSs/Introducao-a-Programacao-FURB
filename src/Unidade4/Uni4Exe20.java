package Unidade4;

import java.util.Scanner;

public class Uni4Exe20 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        float nota1, nota2, nota3, notaExercicios, media;
        char conceito;
        System.out.println("Informe a 1° nota: ");
        nota1 = scanner.nextFloat();
        System.out.println("Informe a 2° nota: ");
        nota2 = scanner.nextFloat();
        System.out.println("Informe a 3° nota: ");
        nota3 = scanner.nextFloat();
        System.out.println("Informe a nota dos Exercicios: ");
        notaExercicios = scanner.nextFloat();
        media = (nota1 + (nota2 * 2) + (nota3 * 3) + notaExercicios) / 7;
        if (media >= 9) {
            conceito = 'A';
            System.out.printf("A média de aproveitamento foi: %.2f. Conceito: %c. Aprovado", media, conceito);
        } else if (media >= 7 && media < 9) {
            conceito = 'B';
            System.out.printf("A média de aproveitamento foi: %.2f. Conceito: %c. Aprovado", media, conceito);
        } else if (media >= 6 && media < 7.5) {
            conceito = 'C';
            System.out.printf("A média de aproveitamento foi: %.2f. Conceito: %c. Aprovado", media, conceito);
        } else if (media >= 4 && media < 6) {
            conceito = 'D';
            System.out.printf("A média de aproveitamento foi: %.2f. Conceito: %c. Reprovado", media, conceito);
        } else {
            if (media < 4) {
                conceito = 'E';
                System.out.printf("A média de aproveitamento foi: %.2f. Conceito: %c. Reprovado", media, conceito);
            }
        }
        scanner.close();
    }
}
