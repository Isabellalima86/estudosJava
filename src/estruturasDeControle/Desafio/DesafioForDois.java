package estruturasDeControle.Desafio;

public class DesafioForDois {
    public static void main(String[] args) {
        String simbolo = "@";
        for (int i = 0; i<=20;i++) {
            System.out.println(simbolo);
            simbolo += "@";
        }

        System.out.println("------------Fim do 1º laço-------------");


        for (String f = "%"; !f.equals("%%%%%%%%%%%"); f+="%"){
            System.out.println(f);
        }
    }
}
