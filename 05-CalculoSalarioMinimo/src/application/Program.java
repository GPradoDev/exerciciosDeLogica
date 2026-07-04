package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    static void main() {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double salarioMinimo = 1293.20;
        double salarioUsuario;
        double qtddDeSalarios;

        salarioUsuario = sc.nextDouble();

        qtddDeSalarios = salarioUsuario / salarioMinimo;

        System.out.printf("A quantidade de salarios minimo que o usuario recebe é: %.2f%n", qtddDeSalarios);



        sc.close();
    }
}