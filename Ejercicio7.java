import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el stock actual: ");
        double stockActual = sc.nextDouble();
        System.out.print("Ingrese el stock mínimo: ");
        double minimo = sc.nextDouble();
        System.out.print("Ingrese el precio de compra por unidad: ");
        double precioCompra = sc.nextDouble();

        double deficit = minimo - stockActual;
        double unidadesComprar = 0;
        double costoReposicion = 0;

        if (deficit > 0) {
            unidadesComprar = (minimo * 1.5) - stockActual;
            costoReposicion = unidadesComprar * precioCompra;
        }

        System.out.println("\n----- CONTROL DE INVENTARIO -----");
        System.out.printf("Déficit: %.2f%n", deficit);
        System.out.printf("Unidades a comprar: %.2f%n", unidadesComprar);
        System.out.printf("Costo de reposición: %.2f%n", costoReposicion);

        sc.close();
    }
}
