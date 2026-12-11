package Unidade4;

import java.util.Scanner;

public class Uni4Exe05 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean resposta;
        System.out.println("A cor é azul? ");
        resposta = scanner.nextBoolean();

        if (resposta) {
            System.out.println("Sim");
        } else {
            System.out.println("Não");
        }
        scanner.close();
    }
}
