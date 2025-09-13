package estruturasDeControle.Desafio;

import java.util.Scanner;

public class DesafioDiaSemana {

    public static void main(String[] args) {
        Scanner diaDaSemana = new Scanner(System.in);

        System.out.println("Escreva um dia da semama");
        String dia = diaDaSemana.next();

        if (dia.equalsIgnoreCase("domingo")){
            System.out.println(1);
        } else if ("segunda-feira".equalsIgnoreCase(dia) || "segunda".equalsIgnoreCase(dia)) {
            System.out.println(2);
        } else if ("terça-feira".equalsIgnoreCase(dia) || "terca-feira".equalsIgnoreCase(dia) || "terça".equalsIgnoreCase(dia) || "terca".equalsIgnoreCase(dia) ) {
            System.out.println(3);
        }else if ("quarta-feira".equalsIgnoreCase(dia) || "quarta".equalsIgnoreCase(dia)) {
            System.out.println(4);
        } else if ("quinta-feira".equalsIgnoreCase(dia) || "quinta".equalsIgnoreCase(dia)) {
            System.out.println(5);
        }else if ("sexta-feira".equalsIgnoreCase(dia) || "sexta".equalsIgnoreCase(dia)) {
            System.out.println(6);
        } else if ("sábado".equalsIgnoreCase(dia) || "sabado".equalsIgnoreCase(dia)) {
            System.out.println(7);
        }else {
            System.out.println("Não é um valor válido");
        }

        diaDaSemana.close();

    }
}
