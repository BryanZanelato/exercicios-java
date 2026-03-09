import java.util.Scanner;

public class primeiro {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double peso, soma = 0, maior = 0, menor = Double.MAX_VALUE;
        int cont = 0;

        System.out.println("Digite o peso do boi (0 para encerrar):");
        peso = sc.nextDouble();

        while (peso > 0) {
            soma += peso;
            cont++;
            if (peso > maior) maior = peso;
            if (peso < menor) menor = peso;

            System.out.println("Digite o próximo peso:");
            peso = sc.nextDouble();
        }

        if (cont > 0) {
            System.out.printf("Média: %.2f kg\n", (soma / cont));
            System.out.println("Mais gordo: " + maior + " kg");
            System.out.println("Mais magro: " + menor + " kg");
        }
    }
}