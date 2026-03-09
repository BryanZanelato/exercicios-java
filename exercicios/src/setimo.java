import java.util.Scanner;

public class setimo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Sexo (M/F): ");
        char sexo = sc.next().toUpperCase().charAt(0);
        System.out.print("Idade: ");
        int idade = sc.nextInt();

        if ((sexo == 'M' && idade >= 18) || (sexo == 'F' && idade >= 21)) {
            System.out.println("Já atingiu a maioridade.");
        } else {
            System.out.println("Ainda não atingiu a maioridade.");
        }
    }
}