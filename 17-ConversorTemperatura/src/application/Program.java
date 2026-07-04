package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double fahrenheit, celsius;

        System.out.println("Diga a temperatura em Fahrenheit: ");
        fahrenheit = sc.nextDouble();

        celsius = (5 * ( fahrenheit-32) / 9);

        System.out.printf("A temperatura em Fahrenheit é: %.2f", fahrenheit);
        System.out.println();
        System.out.printf("A temperatura em Celsius é: %.2f", celsius);

        sc.close();
    }
}