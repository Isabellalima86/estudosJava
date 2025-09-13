package fundamentos;

public class Unarios {

    public static void main(String[] args) {

        int a = 1;
        int b = 2;

        System.out.printf("O valor inicial de b é %s", b);
        System.out.printf(" e o valor inicial de a é %s", a);

        a++; // Isso significa que a = a + 1. Lembrando que o  incremento, poderá ser usando antes ou depois da variável
        a--; // Isso significa que a = a +1. Lembrando que o decremento, poderá ser usando antes ou depois da variável




        b++; // Isso significa que b = b + 1. Lembrando que o  incremento, poderá ser usando antes ou depois da variável
        b--; // Isso significa que b = b +1. Lembrando que o  decremento, poderá ser usando antes ou depois da variável


        System.out.println("\n Mini desafio:");

        System.out.println((++a == b--)?"\nVerdadeiro" : "\nFalso"); // NEsse caso dará verdadeiro, pois como o incremento vem antes da variável
        // ele o Java incrementa, faz a comparação e depois faz a comparação e por último decrementa b, pois o operador para decrementar vem depois da variável
        //então peçla ordem de precedência ele entende que o decremento é "menos" prioritário que a comparação. Nesse ponto a = 2 e b = 2, logo é verdadeiro.

        System.out.printf("\nO valor de b é %s", b);
        System.out.printf("\nO valor de a é %s", a);


        System.out.println((++a == --b)?"\nVerdadeiro" : "\nFalso"); //Nesse caso acontece o inverso da ação anterior

        System.out.printf("\nO valor de b é %s", b);
        System.out.printf("\nO valor de a é %s", a);






    }
}
