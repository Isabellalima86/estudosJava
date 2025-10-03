package classe.Desafios;

public class Jantar {
    public static void main(String[] args) {
        Pessoa p1 = new Pessoa();
        p1.nome = "Marcus";
        p1.peso = 90.3;

        Comida c1 = new Comida();
        c1.nome = "Feijoada";
        c1.peso = 0.650;

        System.out.println(p1.nome + " pesa " + p1.peso + " kg.");
        p1.comer(c1);
        System.out.println("Depois de comer " + c1.nome + ", " + p1.nome + " agora pesa " + p1.peso + " kg.");

    }
}
