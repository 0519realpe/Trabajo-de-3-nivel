import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double subtotal = 0;

        // Leer 5 productos
        for (int i = 1; i <= 5; i++) {
            System.out.print("Ingrese el precio del producto " + i + ": ");
            double precio = sc.nextDouble();
            System.out.print("Ingrese la cantidad del producto " + i + ": ");
            int cantidad = sc.nextInt();

            subtotal += precio * cantidad;
        }

        double iva = subtotal * 0.12;
        double total = subtotal + iva;
        double descuento = 0;

        if (total > 100) {
            descuento = total * 0.10;
            total -= descuento;
        }

        System.out.println("\n----- FACTURA -----");
        System.out.printf("Subtotal: %.2f%n", subtotal);
        System.out.printf("IVA (12%%): %.2f%n", iva);
        System.out.printf("Descuento: %.2f%n", descuento);
        System.out.printf("Total a pagar: %.2f%n", total);

        sc.close();
    }
}
