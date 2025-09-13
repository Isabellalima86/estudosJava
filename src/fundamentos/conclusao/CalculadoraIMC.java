package fundamentos.conclusao;

import java.util.Scanner;

public class CalculadoraIMC {
    public static void main(String[] args) {

        Scanner valor = new Scanner(System.in);

        System.out.println("Incira o peso: ");
        double peso = valor.nextDouble();

        System.out.println("Incira a altura: ");
        double altura = valor.nextDouble();

        double resultado = peso/(altura * altura);


        System.out.printf("O peso do paciente é %.1fKg e a altura do paciente é %.1fm o IMC do paciente é: %.1f.",peso, altura, resultado );


    }
}
