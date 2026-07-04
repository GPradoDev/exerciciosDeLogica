package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    static void main() {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);


        double a, b;
        double c = 0.0;

        System.out.println("Diga o valor de A: ");
        a = sc.nextDouble();
        System.out.println("Diga o valor de B: ");
        b = sc.nextDouble();

        System.out.println("O valor de A é: " + a);
        System.out.println("O valor de B é: " + b);

        c = a;
        a = b;
        b = c;

        System.out.println("Trocando os valores de A por B: ");

        System.out.println("O valor de A é: " + a);
        System.out.println("O valor de B é: " + b);

        sc.close();
    }
}
