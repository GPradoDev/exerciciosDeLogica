package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    static void main() {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o valor do produto: R$ ");
        double valorProduto = sc.nextDouble();

        System.out.println("\n--- CÓDIGOS DE PAGAMENTO ---");
        System.out.println("1 - À Vista em Dinheiro ou Pix (15% de desconto)");
        System.out.println("2 - À Vista no cartão de crédito (10% de desconto)");
        System.out.println("3 - Parcelado no cartão em 2x (Preço normal)");
        System.out.println("4 - Parcelado no cartão em 3x ou mais (10% de juros)");
        System.out.print("Escolha a forma de pagamento (1 a 4): ");

        int codigoPagamento = sc.nextInt();
        double valorFinal = 0.0;

        if (codigoPagamento == 1) {
            valorFinal = valorProduto * 0.85;
            System.out.printf("Pagamento à vista (Dinheiro/Pix). Valor final: R$ %.2f%n", valorFinal);
        } else if (codigoPagamento == 2) {
            valorFinal = valorProduto * 0.90;
            System.out.printf("Pagamento à vista (Cartão). Valor final: R$ %.2f%n", valorFinal);

        } else if (codigoPagamento == 3) {
            valorFinal = valorProduto;
            System.out.printf("Pagamento parcelado em 2x. Valor final: R$ %.2f%n", valorFinal);

        } else if (codigoPagamento == 4) {
            valorFinal = valorProduto * 1.10;
            System.out.printf("Pagamento parcelado em 3x ou mais. Valor final: R$ %.2f%n", valorFinal);

        } else {

            System.out.println("Código de pagamento inválido! Tente novamente.");
        }

        sc.close();
    }
}
