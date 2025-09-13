package estruturasDeControle;

import java.util.Scanner;

public class Laco {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        String escreva= "";

        while (!escreva.equalsIgnoreCase("sair")){
            System.out.println("Escreva uma palavra, ao escrever sair o programa para de imprimir");
            escreva = entrada.next();
        }
    }
}
