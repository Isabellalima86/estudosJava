package fundamentos.conclusao;

import java.util.Scanner;

public class EquacaoSegundoGrau {

    public static void main(String[] args) {
        //Criar um programa que resolve equações do segundo grau
        // (ax2 + bx + c = 0) utilizando a fórmula de Bhaskara. Use como exemplo a = 1, b = 12 e c = -13. Encontre o delta

        Scanner valor = new Scanner(System.in);

        System.out.println("Vamos calcular a fórmula de Bhaskara");

        System.out.println("Digite o valor de a:");
        double a = valor.nextDouble();

        System.out.println("Digite o valor de b:");
        double b = valor.nextDouble();

        System.out.println("Digite o valor de c:");
        double c = valor.nextDouble();

        double delta = (b*b) - 4 * a * c;

        if (delta < 0) {
            System.out.println("A equação não possui raízes reais, pois o Delta é negativo.");
        } else {
            // Cálculo da raiz quadrada do Delta
            double raizDoDelta = Math.sqrt(delta);

            // Cálculo das raízes
            double x1 = (-b + raizDoDelta) / (2 * a);
            double x2 = (-b - raizDoDelta) / (2 * a);

            if (delta == 0) {
                System.out.println("Existe apenas uma raiz real (raízes iguais): x = " + x1);
            } else {
                System.out.println("As raízes reais são:");
                System.out.println("x1 = " + x1);
                System.out.println("x2 = " + x2);
            }
        }
        valor.close();
    }
}
