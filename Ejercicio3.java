import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double notaFinal = 0;
        for (int i = 1; i <= 4; i++) {
            System.out.print("Ingrese la nota del parcial " + i + ": ");
            notaFinal += sc.nextDouble() * 0.15;
        }

        System.out.print("Ingrese la nota del examen final: ");
        notaFinal += sc.nextDouble() * 0.30;

        System.out.print("Ingrese la nota del trabajo final: ");
        notaFinal += sc.nextDouble() * 0.10;

        System.out.printf("\nNota final: %.2f%n", notaFinal);
        if (notaFinal >= 70) {
            System.out.println("Clasificación: APRUEBA ✅");
        } else if (notaFinal >= 60) {
            System.out.println("Clasificación: REMEDIAL ⚠️");
        } else {
            System.out.println("Clasificación: REPRUEBA ❌");
        }

        sc.close();
    }
}
