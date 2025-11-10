import java.util.Scanner;

public class Ejercicio19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el número de invitados: ");
        int invitados = sc.nextInt();

        double carne = invitados * 0.3;
        double bebidas = invitados * 2;
        double postres = invitados * 1;

        double costoTotal = (carne * 12) + (bebidas * 1.5) + (postres * 3);

        if (invitados > 100) {
            costoTotal *= 0.95;
        }

        System.out.println("\n----- COMIDAS PARA EVENTOS -----");
        System.out.printf("Carne: %.2f kg%n", carne);
        System.out.printf("Bebidas: %.2f unidades%n", bebidas);
        System.out.printf("Postres: %.2f unidades%n", postres);
        System.out.printf("Costo total: %.2f%n", costoTotal);

        sc.close();
    }
}
