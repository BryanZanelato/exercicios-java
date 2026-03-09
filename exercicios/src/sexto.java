import java.util.Scanner;

public class sexto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Valor de compra do produto: ");
        double compra = sc.nextDouble();
        double venda;

        if (compra < 20.00) {
            venda = compra * 1.45; // 45% de lucro
        } else {
            venda = compra * 1.30; // 30% de lucro
        }

        System.out.printf("Valor de venda: R$ %.2f\n", venda);
    }
}