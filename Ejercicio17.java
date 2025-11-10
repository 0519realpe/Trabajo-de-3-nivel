import java.util.Scanner;

public class Ejercicio17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el radio del jardín (m): ");
        double radio = sc.nextDouble();

        double area = Math.PI * Math.pow(radio, 2);
        double aguaDiaria = area * 6;
        double costoMensual = aguaDiaria * 30 * 0.15;
        double tiempoRiego = aguaDiaria / 2;

        System.out.println("\n----- SISTEMA DE RIEGO -----");
        System.out.printf("Área del jardín: %.2f m²%n", area);
        System.out.printf("Agua diaria: %.2f L%n", aguaDiaria);
        System.out.printf("Tiempo de riego diario: %.2f minutos%n", tiempoRiego);
        System.out.printf("Costo mensual: %.2f%n", costoMensual);

        sc.close();
    }
}
