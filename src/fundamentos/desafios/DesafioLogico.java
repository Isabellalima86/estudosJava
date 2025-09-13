package fundamentos.desafios;

public class DesafioLogico {
    public static void main(String[] args) {
        //O desafio é, foi chamado para um trabalho, na teça e na quinta. Caso consiga os 2 empregos
        //comprarei uma tv de 50" e levarei a familia para almoçar no shopping, caso só consiga um dos empregos
        // caso só consiga 1 dos empregos, comprarei apenas uma tv de 32" e levarei a familia para tomar um sorvete.


        boolean trabalho1 = false;
        boolean trabalho2 = false;

        //System.out.println((trabalho1 == trabalho2)?"Comprar Tv de 50 polegadas e levar a família para almoçar":"Comprar a TV de 32 polegadas e tomar sorvete");

        if(trabalho1 == true && trabalho2 == true){
            System.out.println("Comprar Tv de 50 polegadas e levar a família para almoçar");

        }else if (trabalho1== true || trabalho2 == true) {
            System.out.println("Comprar a TV de 32 polegadas e tomar sorvete");

        }else {
            System.out.println("Precisamos ficar em casa, pois estou sem trabalho");
        }

    }
}
