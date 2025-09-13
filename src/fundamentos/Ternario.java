package fundamentos;

import java.util.Scanner;

public class Ternario {
    public static void main(String[] args) {

        Scanner n =new Scanner(System.in);

        System.out.println("Escreva a Primeira nota");
        double nota1 = n.nextDouble();

        System.out.println("Escreva a Segunda nota");
        double nota2 = n.nextDouble();

        double media = (nota1 + nota2)/2;

        //System.out.printf("\nA média do aluno é %s", media);

        String resultadoParcial= media >=5 ? "\nprova final": "\nreprovado";
        String resultado = media >= 7 ? "\naprovado" : resultadoParcial;

        System.out.printf("A média do aluno é %s, logo o aluno está %s", media, resultado);

        n.close();
    }
}
