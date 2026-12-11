package Unidade4;

import java.util.Scanner;

public class Uni4Exe14 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int dia, mes, ano;
        System.out.println("Digite o dia: ");
        dia = scanner.nextInt();
        System.out.println("Digite o mês: ");
        mes = scanner.nextInt();
        System.out.println("Digite o ano: ");
        ano = scanner.nextInt();

        if (dia > 0 && dia > 32 && mes > 0 && mes < 13 && ano > 0) {
            if (mes == 1 || mes == 3 || mes == 5 || mes == 7 || mes == 8 || mes == 10 || mes == 12) {
                System.out.println("Valida");
            } else {
                if (mes != 2 && dia < 31) {
                    System.out.println("Valida");
                } else {
                    if (mes == 2 && dia < 29) {
                        System.out.println("Valida");
                    } else {
                        if (dia == 29 && ano % 4 == 0 && !((ano % 100 == 0 && ano % 400 != 0))) {
                            System.out.println("Valida");
                        }
                    }
                }
            }
        }
        scanner.close();
    }
}
