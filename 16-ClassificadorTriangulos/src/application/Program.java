package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o lado A:");
        double a = sc.nextDouble();

        System.out.println("Digite o lado B:");
        double b = sc.nextDouble();

        System.out.println("Digite o lado C:");
        double c = sc.nextDouble();

        System.out.println("--- RESULTADO ---");

        if (a + b > c && a + c > b && b + c > a) {
            System.out.println("Os valores formam um triângulo VÁLIDO.");

            if (a == b && b == c) {
                System.out.println("Tipo: Triângulo EQUILÁTERO (todos os lados iguais).");
            }
            else if (a == b || a == c || b == c) {
                System.out.println("Tipo: Triângulo ISÓSCELES (dois lados iguais).");
            }
            else {
                System.out.println("Tipo: Triângulo ESCALENO (todos os lados diferentes).");
            }

        } else {
            System.out.println("ERRO: Os valores informados NÃO formam um triângulo válido.");
        }

        sc.close();
    }
}