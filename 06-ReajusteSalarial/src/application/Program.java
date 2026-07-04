package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    static void main() {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        double reajuste = x * 1.10;

        System.out.printf("O valor com reajuste de 5%% é: %.2f%n", reajuste);
        sc.close();
    }
}