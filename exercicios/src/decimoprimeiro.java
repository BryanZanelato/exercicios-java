import java.util.Scanner;

public class decimoprimeiro {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double total=0, l=0, a=0, h=0;
        for (int i=1; i<=20; i++) {
            System.out.print("Preço " + i + ": ");
            double p = sc.nextDouble();
            System.out.print("Código (L, A, H): ");
            char c = sc.next().toUpperCase().charAt(0);
            total += p;
            if (c == 'L') l += p; else if (c == 'A') a += p; else if (c == 'H') h += p;
        }
        System.out.printf("Total: %.2f | Limpeza: %.2f | Alimentação: %.2f | Higiene: %.2f\n", total, l, a, h);
    }
}