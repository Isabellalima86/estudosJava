package fundamentos.desafios;

import java.util.Scanner;

public class DesafioAritmetico {
    public static void main(String[] args) {

        Scanner valor = new Scanner(System.in);

        System.out.println(" Escreva o 1º número, inteiro");
        int numero = valor.nextInt();

        System.out.println(" Escreva o 2º número, inteiro");
        int numero2 = valor.nextInt();

        int calculo = numero * numero2;

        int resultado = (int) Math.pow(calculo,2);

        System.out.printf("A multiplicação dos números é %s e o numero elevado ao quadrado é %s", calculo, resultado);

        valor.close();
    }
}
