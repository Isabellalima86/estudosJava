package fundamentos;

public class Atribuicao {

    public static void main(String[] args) {
        int a = 3;
        int b = a;
        int c = a+b;

        c +=b; //Isso representa que c = c + b

        c -=a; //Isso representa que c = c - a

        c *=b; //Isso representa que c = c * b

        c /=a; //Isso representa que c = c / a

        System.out.println(c);

        c%=2; // Isso representa que c = c %2; 0 ou 1 Se der zero numero par se der 1 numero impar

        System.out.println(c);


    }
}
