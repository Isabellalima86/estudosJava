package estruturasDeControle.Desafio;

import java.util.Scanner;

public class DesafioSwitchUm {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        String conceito = "";
        System.out.println("Infome a nota");

        int nota = entrada.nextInt();

        switch (nota){
            case 10: case 9:
                conceito ="+A";
                break;
            case 8:
                conceito = "A";
                break;
            case 7:
                conceito = "+B";
                break;
            case 6:
                conceito = "B";
                break;
            case 5:
                conceito = "C";
                break;
            case 4: case 3:
                conceito = "D";
                break;
            case 2: case 1: case 0:
                conceito = "E";
                break;
            default:
                System.out.println("Nota errada");
        }
        System.out.printf("\nA nota %s, de deixa com conceito %s ", nota, conceito);
    }
}
