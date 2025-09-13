package fundamentos;



import javax.swing.*;

public class ConversaoStringNumero {
public static void main(String[] args) {


        String valor1 = JOptionPane.showInputDialog(
                "Digite o peimeiro número");
        String valor2 = JOptionPane.showInputDialog(
                "Digite o segundo número");

        double numero1 = Double.parseDouble(valor1);
        double numero2 = Double.parseDouble(valor2);
        double resultado = numero1+numero2;

        System.out.println("A soma do primeiro e do segundo valor é: " + resultado);
}

}
