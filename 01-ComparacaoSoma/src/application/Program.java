package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    static void main() {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int a, b, c, soma;
        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();

        soma = a + b;
        System.out.println("A soma entre A e B é: " + soma);

        if (soma < c) {
            System.out.println("A soma entre A e B é menor que C");
        } else {
            System.out.println("A soma entre A e B não é menor que C");
        }

        sc.close();
    }
}