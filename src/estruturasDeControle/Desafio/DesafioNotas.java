package estruturasDeControle.Desafio;

import java.util.Scanner;

public class DesafioNotas {
    public static void main(String[] args) {

        Scanner valor = new Scanner(System.in);

        System.out.println("Insira uma nota: ");
        double nota1 = valor.nextDouble();

        System.out.println("Insira uma nova nota: ");
        double nota2 = valor.nextDouble();

        double media = (nota1 + nota2) / 2;

        if (media >= 7) {
            System.out.printf("As notas %s e %s, tem média igual a %s, então você foi aprovado", nota1, nota2, media);
        } else if (media < 7 && media > 4) {
            System.out.printf("\nAs notas %s e %s, tem média igual a %s, então você está de recuperação", nota1, nota2, media);
        } else {
            System.out.printf("\nAs notas %s e %s, tem média igual a %s, então você foi reprovado", nota1, nota2, media);
        }
    }
}
