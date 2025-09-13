package fundamentos.desafios;

import java.util.Scanner;

public class DesafioConversao {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.println("Digite o Salário do 1º mês:");
        String pagamento1 = s.nextLine().replace(",",".");

        System.out.println("Digite o Salário do 2º mês:");
        String pagamento2 = s.nextLine().replace(",",".");

        System.out.println("Digite o Salário do 3º mês:");
        String pagamento3 = s.nextLine().replace(",",".");

        double salario1 = Double.parseDouble(pagamento1);
        double salario2 = Double.parseDouble(pagamento2);
        double salario3 = Double.parseDouble(pagamento3);

        double soma = salario1 + salario2 + salario3;
        System.out.println("A soma dos salários dos 3 primeiros meses é: " + soma);

        double media = salario1 + salario2 + salario3 / 3;
        System.out.println("A média salárial é: " + media);

        s.close();

    }
}
