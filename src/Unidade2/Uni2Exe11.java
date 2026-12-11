package Unidade2;

import java.util.Scanner;

/*Analise:O enunciado apresenta todos os elementos necessários para resolver o problema.
 * Entrada: a, b, c
 * Processo: areaDoTriangulo = (a * c)/2, areaDoCirculo = raio² * PI, areaDoTrapezio = ((a +b) * c)/2,
 * areaDoQuadrado = b * b, areaDoRetangulo = a * b.
 * Saída: areaDoTriangulo, areaDoCirculo, areaDoTrapezio, areaDoQuadrado, areaDoRetangulo*/
public class Uni2Exe11 {
	public static void main(String[] args){
		Scanner scanner = new Scanner(System.in);
		float a = scanner.nextFloat();
		float b = scanner.nextFloat();
		float c = scanner.nextFloat();
		
		float areaDoTriangulo = (a * c)/2;
		System.out.printf("Área do triângulo retângulo: %.2f%n", areaDoTriangulo);
		//float areaDoCirculo = (float) (Math.pow(c, 2) * Math.PI);
		double areaDoCirculo = Math.pow(c, 2) * Math.PI;
		System.out.printf("Área do círculo: %.2f%n", areaDoCirculo);
		float areaDoTrapezio = ((a + b) * c)/2;
		System.out.printf("Área do trapézio: %.2f%n", areaDoTrapezio);
		float areaDoQuadrado = b * b;
		System.out.printf("Área do quadrado: %.2f%n", areaDoQuadrado);
		float areaDoRetangulo = a * b;
		System.out.printf("Área do retângulo: %.2f", areaDoRetangulo);
		
		
		scanner.close();
	}
}
