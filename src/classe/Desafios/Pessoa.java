package classe.Desafios;


public class Pessoa {
    String nome;
    double peso;

    public Pessoa() {
    }

    public Pessoa(String nome, double peso) {
        this.nome = nome;
        this.peso = peso;
    }

    public void comer(Comida comida) {
        if (comida != null) {
            this.peso += comida.peso;
        } else {
            System.out.println("Faça uma refeição válida!");
        }

    }
}
