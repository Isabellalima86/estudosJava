package estruturasDeControle.Desafio;

import java.util.Scanner;

public class DesafioNumeroPrimo {
    public static void main(String[] args) {
        Scanner valor = new Scanner(System.in);

        System.out.println("Insira um número");
        int numero = valor.nextInt();
        boolean ePrimo = true;

        if (numero <= 1) {
            ePrimo = false;
            System.out.printf("\nO %d e números menores que 1 não são primos", numero);
        } else if (numero == 2) {
            System.out.printf("\nO %d é o único número primo par", numero);
        } else if (numero % 2 == 0) {
            System.out.printf("\nO %d pares maiores que 2 não são primos", numero);
        } else {
            for (int i = 3; i * i <= numero; i += 2) {
                if (numero % i == 0) {
                    System.out.printf("Verifica divisibilidade a partir de 3 até a raiz quadrada do número. Se for divisível, não é primo" +
                            "O %d não é primo", numero);
                    break;
                }
            }
        }
        if (ePrimo) {
            System.out.printf("\nO %d não teve nenhum divisor encontrado, logo é primo", numero);
        }
        valor.close();
    }
}