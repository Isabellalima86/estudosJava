package estruturasDeControle.Desafio;

import java.util.Scanner;

public class AnoBissexto {
    public static void main(String[] args) {
        Scanner valor = new Scanner(System.in);

        System.out.println("Insira um ano com 4 digitos para descobrir se ele é Bissexto");
        int ano = valor.nextInt();

        if (ano %400 == 0 || ((ano % 4 == 0) && (ano % 100 != 0))){
            System.out.printf("\nO ano %d é bissexto",ano);
        } else {
            System.out.printf("\nO ano %d não é bissexto",ano);
        }
    }
}
