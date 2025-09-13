package fundamentos;

import java.util.Scanner;

public class Console {

    public static void main(String[] args) {

        Scanner n = new Scanner(System.in);

        System.out.println("Inclua o nome");
        String nome = n.nextLine();


        System.out.println("Inclua o sobrenome:");
        String sobrenome = n.nextLine();

        System.out.println("Inclua a sua Idade:");
        int idade = n.nextInt();

        System.out.printf("O nome da funcionária é %s %s a idade dessa funcionária é %d anos", nome,sobrenome, idade);

        n.close();

    }

}
