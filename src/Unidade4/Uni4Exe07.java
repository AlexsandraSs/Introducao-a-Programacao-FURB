package Unidade4;

import java.util.Scanner;

public class Uni4Exe07 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int pesoDaCarta, pesoExcedido, quantidadeAdicional;
        float valorAPagar;
        System.out.println("Informe o peso da carta: (em gramas)");
        pesoDaCarta = scanner.nextInt();

        if (pesoDaCarta <= 50) {
            valorAPagar = 0.45f;
        } else {
            pesoExcedido = pesoDaCarta - 50;
            quantidadeAdicional = (pesoExcedido / 20) + 1;
            valorAPagar = (0.45f + 0.45f) * quantidadeAdicional;
        }
        System.out.println("Custo do selo: R$ " + valorAPagar);

        scanner.close();
    }
}
