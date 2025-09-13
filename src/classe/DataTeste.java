package classe;

import java.util.Scanner;

public class DataTeste {
    public static void main(String[] args) {
        Scanner n = new Scanner(System.in);

        Data d3 = new Data();
        String hoje2 = d3.dataFormatada();
        System.out.println(hoje2);


        System.out.printf("\n Escreva o dia, use numeros de 1 a 31");
        Data d1 = new Data();
        d1.dia = n.nextInt();

        System.out.printf("\n Escreva o mês, use numeros de 1 a 12");
        d1.mes = n.nextInt();

        System.out.printf("\n Escreva o ano, use 4 digitos numeros ");
        d1.ano = n.nextInt();

        System.out.printf("\n Escreva a hora, use apenas o numeros inteiros de 1 a 24");
        d1.hora = n.nextInt();

        String hoje = d1.dataFormatada();
        System.out.println(hoje);


        System.out.printf("\n Escreva o dia, use numeros de 1 a 31");
        int dia2 = n.nextInt();

        System.out.printf("\n Escreva o mês, use numeros de 1 a 12");
        int mes2 = n.nextInt();

        System.out.printf("\n Escreva o ano, use 4 digitos numeros ");
        int ano2= n.nextInt();

        Data d2 = new Data(dia2, mes2, ano2);

        System.out.printf("\n Escreva a hora, use apenas o numeros inteiros de 1 a 24");
        d2.hora = n.nextInt();

        String hoje1 = d2.dataFormatada();

        System.out.println(hoje1);

    }
}
