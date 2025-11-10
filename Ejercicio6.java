import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double sueldoBase = 800;
        System.out.print("Ingrese el monto total de ventas: ");
        double ventas = sc.nextDouble();

        double comision;
        if (ventas <= 5000) {
            comision = ventas * 0.05;
        } else if (ventas <= 10000) {
            comision = ventas * 0.08;
        } else {
            comision = ventas * 0.12;
        }

        double sueldoTotal = sueldoBase + comision;

        System.out.println("\n----- SISTEMA DE COMISIONES -----");
        System.out.printf("Sueldo base: %.2f%n", sueldoBase);
        System.out.printf("Comisión: %.2f%n", comision);
        System.out.printf("Sueldo total: %.2f%n", sueldoTotal);

        sc.close();
    }
}
