package classe;

import java.util.Scanner;

public class CadastroPessoasTeste {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        Scanner valor = new Scanner(System.in);

        System.out.println("Escreva o nome da 1ª pessoa do Cadastro: ");
        Pessoa p1 = new Pessoa();
        p1.nome = entrada.nextLine();

        System.out.println("Escreva o sobrenome da 1ª pessoa do Cadastro: ");
        p1.sobrenome = entrada.nextLine();
    }
}
