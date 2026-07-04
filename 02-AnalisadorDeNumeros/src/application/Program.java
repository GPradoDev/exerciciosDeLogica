package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    static void main() {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();

        if (x % 2 == 0) {
            System.out.println("O número é par!");
        } else {
            System.out.println("O número é ímpar!");
        }

        System.out.println("-----------------");

        if (x < 0) {
            System.out.println("O numero é negativo");
        } else {
            System.out.println("O numero é positivo");
        }


        sc.close();
    }
}