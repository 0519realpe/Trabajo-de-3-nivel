import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la meta total a alcanzar: ");
        double meta = sc.nextDouble();
        System.out.print("Ingrese la tasa anual (%): ");
        double tasaAnual = sc.nextDouble();
        System.out.print("Ingrese el número de meses: ");
        int meses = sc.nextInt();

        double iMensual = (tasaAnual / 12) / 100;
        double ahorroMensual = meta * iMensual / (Math.pow(1 + iMensual, meses) - 1);

        System.out.println("\n----- PLAN DE AHORRO -----");
        System.out.printf("Interés mensual: %.4f%n", iMensual);
        System.out.printf("Ahorro mensual necesario: %.2f%n", ahorroMensual);

        sc.close();
    }
}
