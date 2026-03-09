import java.util.Scanner;

public class quarto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double n1, n2, n3, media;

        System.out.println("Digite as 3 notas (0.0 a 10.0):");
        n1 = sc.nextDouble();
        n2 = sc.nextDouble();
        n3 = sc.nextDouble();

        media = (n1 + n2 + n3) / 3;
        System.out.printf("Média Final: %.1f\n", media);

        if (media > 7.0) {
            System.out.println("Aprovado!");
        } else if (media >= 4.0) {
            System.out.printf("Falta %.1f para passar.\n", (7.0 - media));
        } else {
            System.out.println("Reprovado.");
        }
    }
}