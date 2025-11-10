import java.util.Scanner;

public class Ejercicio12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese los puntos acumulados: ");
        int puntosAcumulados = sc.nextInt();
        System.out.print("Ingrese el monto de la nueva compra: ");
        double montoCompra = sc.nextDouble();

        double puntosNuevaCompra = montoCompra / 10;

        if (montoCompra > 500) {
            puntosNuevaCompra *= 2;
        }

        double puntosTotales = puntosAcumulados + puntosNuevaCompra;
        int descuentoDisponible = (int) (puntosTotales / 100) * 10;

        System.out.println("\n----- PROGRAMA DE FIDELIDAD -----");
        System.out.printf("Puntos nuevos: %.0f%n", puntosNuevaCompra);
        System.out.printf("Puntos totales: %.0f%n", puntosTotales);
        System.out.printf("Descuento disponible: $%d%n", descuentoDisponible);

        sc.close();
    }
}
