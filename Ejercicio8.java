import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese su sexo (H/M): ");
        char sexo = sc.next().toUpperCase().charAt(0);
        System.out.print("Ingrese su peso (kg): ");
        double peso = sc.nextDouble();
        System.out.print("Ingrese su altura (m): ");
        double altura = sc.nextDouble();
        System.out.print("Ingrese su edad (años): ");
        int edad = sc.nextInt();
        System.out.print("Ingrese su factor de actividad: ");
        double factor = sc.nextDouble();

        double MB;
        if (sexo == 'H') {
            MB = 10 * peso + 6.25 * altura * 100 - 5 * edad + 5;
        } else {
            MB = 10 * peso + 6.25 * altura * 100 - 5 * edad - 161;
        }

        double calorias = MB * factor;

        System.out.println("\n----- DIETA CALÓRICA -----");
        System.out.printf("Metabolismo basal: %.2f kcal%n", MB);
        System.out.printf("Calorías necesarias diarias: %.2f kcal%n", calorias);

        sc.close();
    }
}
