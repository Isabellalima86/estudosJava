package estruturasDeControle;

public class SwitchComBreak {

    public static void main(String[] args) {

        String casa = "filho";

        switch (casa.toLowerCase()) {
            case "minha" :
                System.out.println("Responsabilidade em dobro");
                break;
            case "pais" :
                System.out.println("Lugar para ser feliz e passar um tempo com a família");
                break;
            case "amigos" :
                System.out.println("Lugar de diversão e fofoca");
                break;
            default:
                System.out.println("Não conheço esse lugar");

        }
    }
}
