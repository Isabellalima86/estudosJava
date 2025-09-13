package fundamentos;

import java.util.Scanner;

public class Aritmeticos {
    public static void main(String[] args) {
        Scanner numero = new Scanner(System.in);

        System.out.println("Entre com o 1º número: ");
        double valor1 = Double.parseDouble(numero.next().replace(",","."));

        System.out.println("Escreva o 2º número: ");
        double valor2 = Double.parseDouble(numero.next().replace(",","."));

        double resultado = valor1 + valor2;

        System.out.printf("A soma dos dos valores é %s", resultado);

        System.out.println("\n------------------------------------------------");

        System.out.println("Entre com o 1º número: ");
        double valor3 = Double.parseDouble(numero.next().replace(",","."));

        System.out.println("Escreva o 2º número: ");
        double valor4 = Double.parseDouble(numero.next().replace(",","."));

        double resultado1 = valor3 - valor4;

        System.out.printf("A subtração dos dos valores é %s", resultado1);

        System.out.println("\n------------------------------------------------");

        System.out.println("Entre com o 1º número: ");
        double valor5 = Double.parseDouble(numero.next().replace(",","."));

        System.out.println("Escreva o 2º número: ");
        double valor6 = Double.parseDouble(numero.next().replace(",","."));

        double resultado2 = valor5 * valor6;

        System.out.printf("A multiplicação dos dos valores é %s", resultado2);

        System.out.println("\n------------------------------------------------");

        System.out.println("Entre com o 1º número: ");
        double valor7 = Double.parseDouble(numero.next().replace(",","."));

        System.out.println("Escreva o 2º número: ");
        double valor8 = Double.parseDouble(numero.next().replace(",","."));

        double resultado3 = valor7 / valor8;
        double resto = valor7 % valor8;

        System.out.printf("A divisão dos dos valores é %s", resultado3);
        System.out.printf("\nO RESTO DA DIVISÃO É %S", resto);

        numero.close();


    }
}
