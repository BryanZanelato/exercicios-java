import java.util.Scanner;

public class oitavo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int op;
        do {
            System.out.println("\n[1] Adição\n[2] Subtração\n[3] Multiplicação\n[4] Divisão\n[5] Finalizar");
            op = sc.nextInt();

            if (op >= 1 && op <= 4) {
                System.out.print("Valor 1: ");
                double v1 = sc.nextDouble();
                System.out.print("Valor 2: ");
                double v2 = sc.nextDouble();

                if (op == 1) System.out.println("Resultado: " + (v1 + v2));
                else if (op == 2) System.out.println("Resultado: " + (v1 - v2));
                else if (op == 3) System.out.println("Resultado: " + (v1 * v2));
                else if (op == 4) {
                    if (v2 != 0) System.out.println("Resultado: " + (v1 / v2));
                    else System.out.println("Erro: Divisão por zero!");
                }
            }
        } while (op != 5);
    }
}