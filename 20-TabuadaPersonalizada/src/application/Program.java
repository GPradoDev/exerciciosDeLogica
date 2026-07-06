package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número inteiro para ver a sua tabuada: ");
        int numero = sc.nextInt();

        System.out.println("--- TABUADA DO " + numero + " ---");

        for (int i = 1; i <= 10; i++) {

            int resultado = numero * i;
            System.out.printf("%d x %d = %d%n", numero, i, resultado);
        }

        sc.close();
    }
}