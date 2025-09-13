package fundamentos;

public class Logica {

    public static void main(String[] args) {


        boolean teste1 = true;
        boolean teste2 = 1 >= 7;

        System.out.printf("Valor do primeiro teste é %s e o valor do segundo teste é %s", teste1, teste2);

        if (teste1 == teste2){

            System.out.println("Verdadeiro\n");
        } else {
            System.out.println("Falso\n");
        }


        System.out.println("Usando a função lambida:\n");
        System.out.println((teste1 == teste2)?"Verdadeiro" : "Falso");


        System.out.println("\nUsando a tabela verdade and");
        System.out.println(teste1 && teste2);

        System.out.println("\nUsando a tabela verdade or");
        System.out.println(teste1 || teste2);

        System.out.println("\nUsando a tabela verdade xor");
        System.out.println(teste1 ^ teste2);

        System.out.println("\nUsando a tabela verdade negação");
        System.out.println(!teste1 == !teste2);

    }
}
