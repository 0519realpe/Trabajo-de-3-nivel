import java.util.Scanner;

public class Ejercicio11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la distancia recorrida (km): ");
        double distancia = sc.nextDouble();
        System.out.print("Ingrese el combustible consumido (litros): ");
        double combustible = sc.nextDouble();
        System.out.print("Ingrese el precio por litro: ");
        double precioLitro = sc.nextDouble();

        double rendimiento = distancia / combustible;
        double consumo100km = combustible * 100 / distancia;
        double costoKm = (combustible * precioLitro) / distancia;
        double costoTotal = combustible * precioLitro;

        System.out.println("\n----- RENDIMIENTO DE COMBUSTIBLE -----");
        System.out.printf("Rendimiento: %.2f km/l%n", rendimiento);
        System.out.printf("Consumo cada 100 km: %.2f L%n", consumo100km);
        System.out.printf("Costo por km: %.2f%n", costoKm);
        System.out.printf("Costo total: %.2f%n", costoTotal);

        sc.close();
    }
}
