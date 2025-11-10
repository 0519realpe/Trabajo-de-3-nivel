import java.util.Scanner;

public class Ejercicio18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el valor inicial del activo: ");
        double valorInicial = sc.nextDouble();
        System.out.print("Ingrese el valor residual: ");
        double valorResidual = sc.nextDouble();
        System.out.print("Ingrese la vida útil (años): ");
        int vidaUtil = sc.nextInt();

        double depreciacionAnual = (valorInicial - valorResidual) / vidaUtil;

        System.out.println("\n----- DEPRECIACIÓN ANUAL -----");
        for (int i = 1; i <= vidaUtil; i++) {
            double valorContable = valorInicial - (depreciacionAnual * i);
            double depreciacionAcumulada = depreciacionAnual * i;
            System.out.printf("Año %d -> Valor contable: %.2f | Depreciación acumulada: %.2f%n",
                    i, valorContable, depreciacionAcumulada);
        }

        sc.close();
    }
}
