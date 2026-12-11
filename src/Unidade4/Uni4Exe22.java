package Unidade4;

import java.util.Scanner;

public class Uni4Exe22 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao;
        String mensagem = "";
        System.out.printf("Escolha a opção: %n1 - Ciência da Computação"
                + "%n2 - Licenciatura da Computação"
                + "%n3 - Sistemas de Informação%n");
        opcao = scanner.nextInt();
        switch (opcao) {
            case 1:
                mensagem = "Bacharel em Ciência da Computação";
                break;
            case 2:
                mensagem = "Licenciado em Computação";
                break;
            case 3:
                mensagem = "Bacharel em Sistemas de Informação";
                break;
            default:
                mensagem = "Opção invalida";
        }
        System.out.println(mensagem);
        scanner.close();
    }
}
