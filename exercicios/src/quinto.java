import java.util.Scanner;

public class quinto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Valor da hora aula: ");
        double valorHora = sc.nextDouble();
        System.out.print("Aulas ministradas: ");
        int aulas = sc.nextInt();
        System.out.print("% Desconto INSS: ");
        double inss = sc.nextDouble();

        double bruto = valorHora * aulas;
        double liquido = bruto - (bruto * (inss / 100));

        System.out.printf("Salário Líquido: R$ %.2f\n", liquido);
    }
}