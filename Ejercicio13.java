import java.util.Scanner;

public class Ejercicio13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el largo del terreno (m): ");
        double largo = sc.nextDouble();
        System.out.print("Ingrese el ancho del terreno (m): ");
        double ancho = sc.nextDouble();

        double area = largo * ancho;
        double fertilizante = area * 0.05;
        double sacos = Math.ceil(fertilizante / 25);
        double costoTotal = sacos * 45;

        System.out.println("\n----- CÁLCULO DE FERTILIZANTE -----");
        System.out.printf("Área del terreno: %.2f m²%n", area);
        System.out.printf("Fertilizante necesario: %.2f kg%n", fertilizante);
        System.out.printf("Sacos necesarios: %.0f%n", sacos);
        System.out.printf("Costo total: %.2f%n", costoTotal);

        sc.close();
    }
}
