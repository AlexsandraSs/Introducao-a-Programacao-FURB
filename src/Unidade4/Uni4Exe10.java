package Unidade4;

import java.util.Scanner;

public class Uni4Exe10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int idadeDeMarquinhos, idadeDeZezinho, idadeDeLuluzinha;
        System.out.println("Informe a idade de Maquinhos: ");
        idadeDeMarquinhos = scanner.nextInt();
        System.out.println("Informe a idade de Zezinho: ");
        idadeDeZezinho = scanner.nextInt();
        System.out.println("Informe a idade de Luluzinha: ");
        idadeDeLuluzinha = scanner.nextInt();

        if (idadeDeMarquinhos < idadeDeZezinho && idadeDeMarquinhos < idadeDeLuluzinha) {
            System.out.println("O Marquinhos é o caçula.");
        } else if (idadeDeZezinho < idadeDeMarquinhos && idadeDeZezinho < idadeDeLuluzinha) {
            System.out.println("O Zezinho é o caçula.");
        } else {
            System.out.println("A Luluzinha é a caçula.");

        }
        scanner.close();
    }
}
