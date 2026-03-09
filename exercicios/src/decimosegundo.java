import java.util.Scanner;

public class decimosegundo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m1=0, m2=0, m3=0, total=0, op;
        while (true) {
            System.out.print("Opção (1, 2, 3 ou 0): ");
            op = sc.nextInt();
            if (op == 0) break;
            total++;
            if (op == 1) m1++; else if (op == 2) m2++; else if (op == 3) m3++;
        }
        if (total > 0) {
            System.out.printf("Mix 1: %.1f%% | Mix 2: %.1f%% | Mix 3: %.1f%%\n",
                (m1*100.0/total), (m2*100.0/total), (m3*100.0/total));
        }
    }
}