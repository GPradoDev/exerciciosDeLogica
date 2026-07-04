package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    static void main() {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int a, b, c;

        System.out.println("Imprima os valores A, B e C: ");
        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();

        System.out.println("Valores em ordem decrescente:");

        if (a > b && a > c) {
            if (b > c) {
                System.out.println(a + " - " + b + " - " + c);
            } else {
                System.out.println(a + " - " + c + " - " + b);
            }
        } else if (b > a && b > c) {
            if (a > c) {
                System.out.println(b + " - " + a + " - " + c);
            } else {
                System.out.println(b + " - " + c + " - " + a);
            }
        } else {
            if (a > b) {
                System.out.println(c + " - " + a + " - " + b);
            } else {
                System.out.println(c + " - " + b + " - " + a);
            }
        }

        sc.close();
    }
}