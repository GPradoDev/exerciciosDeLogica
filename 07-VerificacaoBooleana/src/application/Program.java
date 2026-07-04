package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    static void main() {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite true ou false para o valor 1:");
        boolean valor1 = sc.nextBoolean();

        System.out.println("Digite true ou false para o valor 2:");
        boolean valor2 = sc.nextBoolean();

        if (valor1 && valor2) {
            System.out.println("Os dois valores são VERDADEIROS.");
        }

        else if (!valor1 && !valor2) {
            System.out.println("Os dois valores são FALSOS.");
        }

        else {
            System.out.println("Os valores são diferentes.");
        }

        sc.close();
    }
}