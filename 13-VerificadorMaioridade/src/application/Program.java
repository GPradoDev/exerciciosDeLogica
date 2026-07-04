package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    static void main() {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Diga o seu nome e a sua idade: ");
        String nome = sc.nextLine();
        int idade = sc.nextInt();

        if (idade >= 18) {
            System.out.printf("%s é maior de idade.", nome);
        } else {
            System.out.printf("%s é menor de idade.", nome);
        }

        sc.close();
    }
}
