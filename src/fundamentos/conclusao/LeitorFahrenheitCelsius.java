package fundamentos.conclusao;

import java.util.Scanner;

public class LeitorFahrenheitCelsius {
    public static void main(String[] args) {

        Scanner temperatura = new Scanner(System.in);

        System.out.println("Digite o valor de uma temperatura em fahrenheit: ");
        double tempFahrenheit = temperatura.nextDouble();
        final int fatorSubtracao = 32;
        final double fatorMultiplicacao = 5/9.0;

        double temperaturaC = (tempFahrenheit - fatorSubtracao) * fatorMultiplicacao;

        System.out.printf("%.1f°F em Celsius é %.1f°C",tempFahrenheit,temperaturaC);

        temperatura.close();
    }
}
