package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    static void main() {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int anoAtual = 2026;

        System.out.println("Digite o ano em que você nasceu: ");
        int anoNascimento = sc.nextInt();

        int anos = anoAtual - anoNascimento;
        int meses = anos * 12;
        int dias = anos * 365;

        System.out.println("--- RESULTADO ---");
        System.out.printf("Você já viveu aproximadamente:%n");
        System.out.printf("%d anos%n", anos);
        System.out.printf("%d meses%n", meses);
        System.out.printf("%d dias%n", dias);



        sc.close();
    }
}
