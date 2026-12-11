package Unidade4;

import java.util.Scanner;

public class Uni4Exe16 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int idadeH1, idadeH2, idadeM1, idadeM2, homemMaisVelho, homemMaisNovo, mulherMaisVelha, mulherMaisNova, soma,
                produto;
        System.out.println("Digite a idade do 1° homem e do 2° homem: ");
        idadeH1 = scanner.nextInt();
        idadeH2 = scanner.nextInt();
        System.out.println("Digite a idade da 1° mulher e da 2° mulher:  ");
        idadeM1 = scanner.nextInt();
        idadeM2 = scanner.nextInt();

        if (idadeH1 > idadeH2) {
            homemMaisVelho = idadeH1;
            homemMaisNovo = idadeH2;
        } else {
            homemMaisVelho = idadeH2;
            homemMaisNovo = idadeH1;
        }

        if (idadeM1 > idadeM2) {
            mulherMaisVelha = idadeM1;
            mulherMaisNova = idadeM2;
        } else {
            mulherMaisVelha = idadeM2;
            mulherMaisNova = idadeM1;
        }

        soma = homemMaisVelho + mulherMaisNova;
        produto = homemMaisNovo * mulherMaisVelha;

        System.out.printf("Soma: %d%nProduto: %d", soma, produto);
        scanner.close();
    }
}
