package fundamentos.desafios;

import java.util.Scanner;

public class DesafioTernario {
    public static void main(String[] args) {

        Scanner valor = new Scanner(System.in);

        System.out.println("Digite o valor da maçã");
        double produto = valor.nextDouble();

        System.out.println("Digite o valor da uva");
        double produto2 = valor.nextDouble();

        System.out.println("Digite o valor do morango");
        double produto3 = valor.nextDouble();

        double subtotal = produto+produto2+produto3;
        double desconto = 0;

        if(produto !=0 && produto2 !=0 && produto3 !=0 ){
            desconto = (subtotal*10/100);
            System.out.println(desconto);

        } else if(produto !=0 || produto2 !=0 || produto3 !=0){
            desconto = (subtotal*5/100);
            System.out.println(desconto);
        } else {
            System.out.println(desconto);
        }

        double total= subtotal - desconto;
            System.out.printf("\nPopr comprar totos os produtos você recebeu um desconto de: %s, no total de %s e pagará %s ",
                    desconto, subtotal, total);

    }
}
