package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int francisco = 150;
        int sara = 110;

        double anos = 0.0;

        while (sara <= francisco) {
            anos ++;
            francisco = francisco +2;
            sara = sara +3;
        }

        System.out.println("Foram necessários " + anos + " anos para que Sara ultrapassasse Francisco.");
        System.out.printf("Altura final de Sara: %.2f metros.%n", (sara / 100.0));
        System.out.printf("Altura final de Francisco: %.2f metros.%n", (francisco / 100.0));

        sc.close();
    }
}