package fundamentos.conclusao;

import java.util.Scanner;

public class CalculoQuadradoCubo {
    public static void main(String[] args) {
        Scanner valor = new Scanner(System.in);

        System.out.println(" Escreva o 1º número, inteiro");
        int numero = valor.nextInt();

        System.out.println(" Escreva o 2º número, inteiro");
        int numero2 = valor.nextInt();

        int calculo = numero * numero2;

        int resultado = (int) Math.pow(calculo,2);
        int resultado1 = (int) Math.pow(calculo,3);

        System.out.printf("A multiplicação dos números é %s e o numero elevado ao quadrado é %s, e o mesmo numero elevado ao cubo é %s", calculo, resultado, resultado1);

        valor.close();
    }
}
