import java.util.Scanner;

public class Ejercicio14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el monto del préstamo: ");
        double monto = sc.nextDouble();
        System.out.print("Ingrese la tasa anual (%): ");
        double tasaAnual = sc.nextDouble();
        System.out.print("Ingrese el número de meses: ");
        int meses = sc.nextInt();

        double iMensual = (tasaAnual / 12) / 100;
        double cuotaMensual = monto * iMensual * Math.pow(1 + iMensual, meses) / (Math.pow(1 + iMensual, meses) - 1);
        double totalPagar = cuotaMensual * meses;
        double interesTotal = totalPagar - monto;

        System.out.println("\n----- PRÉSTAMO PERSONAL -----");
        System.out.printf("Cuota mensual: %.2f%n", cuotaMensual);
        System.out.printf("Total a pagar: %.2f%n", totalPagar);
        System.out.printf("Interés total: %.2f%n", interesTotal);

        sc.close();
    }
}
