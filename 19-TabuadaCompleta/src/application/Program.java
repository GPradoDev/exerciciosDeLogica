package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um número parar ver sua tabuada");
        int numero = sc.nextInt();

        for (int i = 0; i < 10; i++) {
            int resultado = numero * i;

            System.out.printf("%d x %d = %d%n", numero, i, resultado);
        }

        sc.close();
    }
}