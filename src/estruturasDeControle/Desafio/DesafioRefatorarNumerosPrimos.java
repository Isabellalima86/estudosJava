//package estruturasDeControle.Desafio;
//
//import java.util.Scanner;
//
//public class DesafioRefatorarNumerosPrimos {
//
//    public static void main(String[] args) {
//        int contadorDeDivisores =0;
//        Scanner valor = new Scanner(System.in);
//
//        System.out.println("Insira um número");
//        int numero = valor.nextInt();
//        // boolean ePrimo = true;
//
//        for (int i = 2; i < numero; i++) {
//            if (numero % i == 0) {
//                contadorDeDivisores++;
//            }
//        }
//        switch (contadorDeDivisores) {
//
//            case 0:
//                System.out.printf("O numero %s é um numero primo.", numero);
//                break;
//
//            default:
//                System.out.printf("O numero %s não é um numero primo.", numero);
//
//        }
//
//        valor.close();
//    }
//
//}
package estruturasDeControle.Desafio;

import java.util.Scanner;

public class DesafioRefatorarNumerosPrimos {

    public static void main(String[] args) {
        Scanner valor = new Scanner(System.in);

        System.out.println("Insira um número inteiro positivo:");
        int numero = valor.nextInt();

        String resultado; // Variável para armazenar a mensagem final

        // Lógica de verificação de número primo
        if (numero <= 1) {
            // Números <= 1 não são primos por definição
            resultado = "não é um número primo.";
        } else if (numero == 2) {
            // 2 é o único número primo par
            resultado = "é o único número primo par.";
        } else if (numero % 2 == 0) {
            // Números pares maiores que 2 não são primos
            resultado = "não é um número primo.";
        } else {
            // Verifica divisores ímpares a partir de 3 até a raiz quadrada do número
            boolean ehDivisivel = false; // Flag para indicar se encontrou algum divisor
            // Usamos Math.sqrt() para otimizar a verificação até a raiz quadrada
            for (int i = 3; i <= Math.sqrt(numero); i += 2) {
                if (numero % i == 0) {
                    ehDivisivel = true;
                    break; // Encontrou um divisor, não precisa continuar
                }
            }

            // Utilizando o switch com base na flag ehDivisivel
            switch (Boolean.compare(ehDivisivel, false)) { // Compara ehDivisivel com false
                case 0: // ehDivisivel é true (ou seja, encontrou um divisor)
                    resultado = "não é um número primo.";
                    break;
                case 1: // ehDivisivel é false (ou seja, não encontrou nenhum divisor)
                    resultado = "é um número primo.";
                    break;
                default: // Caso inesperado, embora não deva ocorrer com boolean
                    resultado = "tem um status de verificação inesperado.";
                    break;
            }
        }

        // Imprime o resultado final
        System.out.printf("O número %d %s\n", numero, resultado);

        valor.close();
    }
}