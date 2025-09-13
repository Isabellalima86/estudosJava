package fundamentos.desafios;

import java.util.Scanner;

public class DesafioCalculadora1 {
    public static void main(String[] args) {

        Scanner e = new Scanner(System.in);

        System.out.println("Entre com o 1º numero: ");
        double numero = e.nextDouble();

        System.out.println("Entre com o 2º numero: ");
        double numero1 = e.nextDouble();

        System.out.println("Entre com o operador (+,/,-,*): ");
        String operador = e.next();

        double resultado = "+".equals(operador) ? numero + numero1 : 0;
        resultado = "-".equals(operador) ? numero - numero1 : resultado;
        resultado = "*".equals(operador) ? numero * numero1 : resultado;
        resultado = "/".equals(operador) ? numero / numero1 : resultado;
        resultado = "%".equals(operador) ? numero * numero1 : resultado;


        System.out.printf("%.2f %s %.2f = %.2f", numero, operador, numero1,resultado);

        e.close();
    }
}
