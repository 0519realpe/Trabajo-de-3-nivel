import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el alto de la pared (m): ");
        double alto = sc.nextDouble();
        System.out.print("Ingrese el largo de la pared (m): ");
        double largo = sc.nextDouble();

        double areaPared = alto * largo;
        double areaLadrillo = 0.25 * 0.12; // 0.03 m2
        double ladrillosNecesarios = areaPared / areaLadrillo;
        double mezclaNecesaria = ladrillosNecesarios * 0.5;
        double costoTotal = (ladrillosNecesarios * 0.75) + (mezclaNecesaria * 2.50);

        System.out.println("\n----- CÁLCULO DE MATERIALES -----");
        System.out.printf("Área de la pared: %.2f m²%n", areaPared);
        System.out.printf("Ladrillos necesarios: %.0f%n", ladrillosNecesarios);
        System.out.printf("Mezcla necesaria: %.2f kg%n", mezclaNecesaria);
        System.out.printf("Costo total: %.2f%n", costoTotal);

        sc.close();
    }
}
