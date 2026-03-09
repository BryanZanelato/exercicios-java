import java.util.Scanner;

public class segundo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Tempo gasto (horas): ");
        double tempo = sc.nextDouble();
        System.out.print("Velocidade média (km/h): ");
        double vel = sc.nextDouble();
        System.out.print("Quantidade de litros consumidos: ");
        double litros = sc.nextDouble();

        double distancia = tempo * vel;
        double consumo = distancia / litros;

        System.out.println("Distância percorrida: " + distancia + " km");
        System.out.println("Consumo: " + consumo + " km/l");
    }
}