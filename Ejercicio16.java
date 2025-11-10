import java.util.Scanner;

public class Ejercicio16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de productos: ");
        int productos = sc.nextInt();

        int cajas = (int) Math.ceil(productos / 12.0);
        double pesoTotal = cajas * 2;
        double costoEnvio = 5 + (pesoTotal * 0.75);

        System.out.println("\n----- EMPAQUE Y ENVÍO -----");
        System.out.printf("Cajas necesarias: %d%n", cajas);
        System.out.printf("Peso total: %.2f kg%n", pesoTotal);
        System.out.printf("Costo de envío: %.2f%n", costoEnvio);

        sc.close();
    }
}
