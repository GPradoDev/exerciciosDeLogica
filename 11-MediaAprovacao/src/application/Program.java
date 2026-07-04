package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    static void main() {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double nota1, nota2, nota3, nota4, media;
        String name;

        System.out.print("Diga o nome do aluno: ");
        name = sc.nextLine();

        System.out.print("Diga as notas do aluno: ");
        nota1 = sc.nextDouble();
        nota2 = sc.nextDouble();
        nota3 = sc.nextDouble();
        nota4 = sc.nextDouble();

        media = (nota1 + nota2 + nota3 + nota4) / 4;

        System.out.println();

        if (media >= 7) {
            System.out.printf("O aluno %s foi aprovado com média %.2f!%n", name, media);
        } else {
            System.out.printf("O aluno %s foi reprovado com média %.2f!%n", name, media);
        }

        sc.close();
    }
}
