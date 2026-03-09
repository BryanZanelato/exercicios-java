import java.util.Scanner;

public class decimoquarto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Salário do funcionário: ");
        double sal = sc.nextDouble();
        double desconto;

        if (sal < 1000.00) {
            desconto = sal * 0.05;
        } else if (sal <= 2000.00) {
            desconto = sal * 0.10;
        } else {
            desconto = sal * 0.15;
        }

        System.out.printf("Desconto: R$ %.2f\n", desconto);
        System.out.printf("Salário Líquido: R$ %.2f\n", (sal - desconto));
    }
}