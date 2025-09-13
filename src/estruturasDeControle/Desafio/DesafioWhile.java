package estruturasDeControle.Desafio;

import java.util.Scanner;

public class DesafioWhile {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int quantidadeDeNotas = 0;
        double nota=0;
        double total=0;
        System.out.println("Para sair do programa insira -1, para seguir com o programa ditite notas de 0 a 10");

        while(nota != -1){
            System.out.println("Informe as notas: ");
            nota = entrada.nextDouble();

            if(nota<=10 && nota>=0) {
                total += nota;
                quantidadeDeNotas++;
            } else if (nota != -1) {
                System.out.println("Nota Inválida");
            } else {
                System.out.println("Mostrando a média das notas!");
            }

        }
        //calcular a média

        double media = total / quantidadeDeNotas;
        System.out.printf("\nMédia = %s",media);


        entrada.close();
    }
}
