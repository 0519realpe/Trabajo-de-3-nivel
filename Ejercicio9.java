import java.util.Scanner;

public class Ejercicio9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el número de noches: ");
        int noches = sc.nextInt();

        System.out.println("Seleccione el tipo de habitación:");
        System.out.println("1. Económica ($50)");
        System.out.println("2. Ejecutiva ($80)");
        System.out.println("3. Suite ($120)");
        int tipo = sc.nextInt();

        double costoNoche = switch (tipo) {
            case 1 -> 50;
            case 2 -> 80;
            case 3 -> 120;
            default -> 0;
        };

        double costoBase = noches * costoNoche;
        double descuento = (noches > 5) ? costoBase * 0.10 : 0;
        double impuesto = costoBase * 0.08;
        double total = costoBase - descuento + impuesto;

        System.out.println("\n----- RESERVA DE HOTEL -----");
        System.out.printf("Costo base: %.2f%n", costoBase);
        System.out.printf("Descuento: %.2f%n", descuento);
        System.out.printf("Impuesto (8%%): %.2f%n", impuesto);
        System.out.printf("Total a pagar: %.2f%n", total);

        sc.close();
    }
}
