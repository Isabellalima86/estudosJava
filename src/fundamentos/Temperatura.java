package fundamentos;

public class Temperatura {
    public static void main(String[] args) {

//        double temperaturaF = 240;
//        double temperaturaC = (temperaturaF -32) * 5/9;
//
//        System.out.println(temperaturaC);

        double temperaturaF = 86;
        final int fatorSubtracao = 32;
        final double fatorMultiplicacao = 5/9.0;

        double temperaturaC = ((temperaturaF - fatorSubtracao) * fatorMultiplicacao);

        System.out.println("A conversão de"+ " " + temperaturaF+"°F" +" " + "em celsius é " + " " + temperaturaC +"°C");
    }
}
