package estruturasDeControle.Desafio;

import java.util.Scanner;

public class DesafioParImpar {
    public static void main(String[] args) {
        Scanner valor = new Scanner(System.in);

        System.out.println("Digite um valor para verificar se é Par ou Impar");
        int numero = valor.nextInt();

        if (numero %2 == 0){
            System.out.printf("\nO número %d e um número par!", numero);
        } else {
            System.out.printf("\nO número %d e um número Impar!", numero);
        }
    }
}
