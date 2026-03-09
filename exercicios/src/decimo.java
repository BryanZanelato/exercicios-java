import java.util.Scanner;

public class decimo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a=0, b=0, c=0, d=0, e=0, total=0, idade;
        while (true) {
            System.out.print("Idade (<=0 encerra): ");
            idade = sc.nextInt();
            if (idade <= 0) break;
            total++;
            if (idade <= 15) a++;
            else if (idade <= 30) b++;
            else if (idade <= 45) c++;
            else if (idade <= 60) d++;
            else e++;
        }
        if (total > 0) {
            System.out.printf("A: %.1f%% | B: %.1f%% | C: %.1f%% | D: %.1f%% | E: %.1f%%\n",
                (a*100.0/total), (b*100.0/total), (c*100.0/total), (d*100.0/total), (e*100.0/total));
        }
    }
}