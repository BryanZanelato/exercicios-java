import java.util.Scanner;

public class nono {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ano de nascimento: ");
        int ano = sc.nextInt();
        int idade = 2026 - ano; // Considerando ano atual 2026

        System.out.println("Idade: " + idade);
        System.out.println("Pode votar: " + (idade >= 16));
        System.out.println("Pode tirar CNH: " + (idade >= 18));
    }
}