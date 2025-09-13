package fundamentos.conclusao;

import java.util.Scanner;

public class LeitorCelsiusFahrenheit {
    public static void main(String[] args) {
        Scanner temperatura = new Scanner(System.in);

        System.out.println("Digite o valor de uma temperatura em fahrenheit: ");
        double tempCelsius = temperatura.nextDouble();
        final int fatorSoma = 32;
        final double fatorMultiplicacao = 9/5.0;

        double temperaturaF = (tempCelsius * fatorMultiplicacao) + fatorSoma;

        System.out.printf("%.1f°C em Fahrenheit é %.1f°F",tempCelsius,temperaturaF);

        temperatura.close();
    }
}

