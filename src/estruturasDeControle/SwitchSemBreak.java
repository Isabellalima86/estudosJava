package estruturasDeControle;

public class SwitchSemBreak {
    public static void main(String[] args) {

        String faixa ="preta";

        switch (faixa.toLowerCase()){
            case "preta":
                System.out.println("melhor");

            case "amarelo":
                System.out.println("muito bom");

            case "Verde":
                System.out.println("bom");

            case "Azul":
                System.out.println("ruim");

            case "branco":
                System.out.println("péssimo");
                break;
            default:
                System.out.println("Não sei de nada");

        }

    }
}
