import java.util.Scanner;

public class terceiro {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Altura (ex: 1,75): ");
        double h = sc.nextDouble();
        System.out.print("Sexo (M/F): ");
        char sexo = sc.next().toUpperCase().charAt(0);

        double pesoIdeal;
        if (sexo == 'M') {
            pesoIdeal = (72.7 * h) - 58;
        } else {
            pesoIdeal = (62.1 * h) - 44.7;
        }
        System.out.printf("Seu peso ideal é: %.2f kg\n", pesoIdeal);
    }
}