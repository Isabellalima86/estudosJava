package fundamentos.conclusao;

import java.util.Scanner;

public class CalculoTriangulo {
    public static void main(String[] args) {
        //leia o valor da base e da altura de um triângulo e calcule a área.

        Scanner valor = new Scanner(System.in);

        System.out.println("Digite a base do trigangulo: ");
        double base = valor.nextDouble();

        System.out.println("Digite a altura do trigangulo: ");
        double altura = valor.nextDouble();

        double area = (base * altura)/2;

        System.out.printf("O valor da base do triangulo é %.2f, altura do triangulo é %.2f, a base, a base do triangulo é %.2f",base, altura,area);


    }
}
