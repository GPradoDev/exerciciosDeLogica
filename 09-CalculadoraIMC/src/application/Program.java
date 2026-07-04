package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    static void main() {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double peso, altura, imc;

        System.out.print("Informe seu PESO: ");
        peso = sc.nextDouble();
        System.out.print("Informe sua ALTURA: ");
        altura = sc.nextDouble();

        imc = peso / (altura * altura);

        if (imc < 18.5) {
            System.out.println("Abaixo do peso");
        }
        else if (imc < 25.0) {
            System.out.println("Peso ideal, parabéns!");
        }
        else if (imc < 30.0) {
            System.out.println("Levemente acima do peso");
        }
        else if (imc < 35.0) {
            System.out.println("Obesidade grau I");
        }
        else if (imc < 40.0) {
            System.out.println("Obesidade grau II (severa)");
        }
        else {
            System.out.println("Obesidade grau III (mórbida)");
        }

        sc.close();
    }
}