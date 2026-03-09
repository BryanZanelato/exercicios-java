import java.util.Scanner;

public class decimoterceiro {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double soma = 0, temp;
        for (int i = 1; i <= 15; i++) {
            do {
                System.out.print("Dia " + i + " (>28): ");
                temp = sc.nextDouble();
            } while (temp <= 28);
            soma += temp;
        }
        System.out.printf("Média: %.2f °C\n", (soma / 15));
    }
}