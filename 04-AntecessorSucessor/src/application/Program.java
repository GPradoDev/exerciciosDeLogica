package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    static void main() {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        System.out.println("O antecessor de X é: " + (x - 1));
        System.out.println("O sucessor de X é: " + (x + 1));

        sc.close();
    }
}