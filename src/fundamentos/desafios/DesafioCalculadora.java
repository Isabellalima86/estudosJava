package fundamentos.desafios;

import java.util.Scanner;

public class DesafioCalculadora {

    public static void main(String[] args) {
        Scanner valor = new Scanner(System.in);

        System.out.println("Escreva o primeiro numero: ");
        double numero = valor.nextDouble();

        System.out.println("Escreva o operador (+,-,*,/ para fazer o cálculo)");
        char operador = valor.next().charAt(0);

        System.out.println("Escreva o segundo numero: ");
        double numero1 = valor.nextDouble();

        if (numero!=0 && numero1!=0){
            System.out.println("vamos calcular");
        }else {
            System.out.println("Você precisa digitar 2 numeros e um operador");
            return;
        }

        double resultado =0;

        switch (operador){
            case '+':
                resultado = numero + numero1;
                break;
            case '-':
                resultado = numero - numero1;
                break;
            case '*':
                resultado = numero * numero1;
                break;
            case '/':
//                if(numero1 !=0) {
//                    resultado = numero / numero1;
//                }else {
//                    System.out.println("Erro: Divisão por zero não é permitida!");
//                    return;
//                }
                resultado = numero / numero1;
                break;
            default:
                System.out.println("Operador inválido!");
                return;

        }

        System.out.printf("O resultado é:%s", resultado);
        valor.close();
}

}
