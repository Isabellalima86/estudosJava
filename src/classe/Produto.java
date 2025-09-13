package classe;

public class Produto {
    String nome;
    double preco;
    double desconto;

    Produto(String NomeInicial){
        nome = NomeInicial;
    }

    double precoComDesconto(){
        return preco * (1 - desconto);
    }
}
