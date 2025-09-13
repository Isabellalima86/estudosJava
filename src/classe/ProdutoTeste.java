package classe;

import java.util.Scanner;

public class ProdutoTeste {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Scanner valor = new Scanner(System.in);

        System.out.println("Informe o nome do 1º produto");
        String nome = entrada.nextLine();
        Produto p1 = new Produto(nome);

        System.out.println("Informe o valor do 1º produto");
        p1.preco = valor.nextDouble();
        System.out.println("Informe o desconto do 1º produto");
        p1.desconto = valor.nextDouble();

        double precoFinal = p1.precoComDesconto();

        System.out.println("Informe o nome do 2º produto");
        nome = entrada.nextLine();
        Produto p2 = new Produto(nome);
        System.out.println("Informe o valor do 2º produto");
        p2.preco = valor.nextDouble();
        System.out.println("Informe o desconto do 2º produto");
        p2.desconto = valor.nextDouble();

        double precoFinal1 = p2.precoComDesconto();


        System.out.printf("\nO(A) %s, está custando %s e você ganhou o desconto de %s. Logp vc pagará %s", p1.nome, p1.preco, p1.desconto, precoFinal);
        System.out.printf("\nO(A) %s, está custando %s e você ganhou o desconto de %s. Logp vc pagará %s", p2.nome, p2.preco, p2.desconto, precoFinal1);


    }
}
