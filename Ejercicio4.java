import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el ingreso mensual: ");
        double ingreso = sc.nextDouble();

        double alimentacion = ingreso * 0.25;
        double vivienda = ingreso * 0.30;
        double transporte = ingreso * 0.15;
        double educacion = ingreso * 0.10;
        double ocio = ingreso * 0.05;
        double ahorros = ingreso - (alimentacion + vivienda + transporte + educacion + ocio);

        System.out.println("\n----- PRESUPUESTO MENSUAL -----");
        System.out.printf("Alimentación: %.2f%n", alimentacion);
        System.out.printf("Vivienda: %.2f%n", vivienda);
        System.out.printf("Transporte: %.2f%n", transporte);
        System.out.printf("Educación: %.2f%n", educacion);
        System.out.printf("Ocio: %.2f%n", ocio);
        System.out.printf("Ahorros: %.2f%n", ahorros);

        sc.close();
    }
}
