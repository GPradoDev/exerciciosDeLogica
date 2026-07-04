package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    static void main() {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int a = 0;
        int b = 0;
        int c = 0;

        a = sc.nextInt();
        b = sc.nextInt();

        if (a == b) {
            c = a + b;
        } else {
            c = a * b;
        }
        System.out.println(c);

        sc.close();
    }
}
