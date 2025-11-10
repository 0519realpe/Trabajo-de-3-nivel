import java.util.Scanner;

public class Ejercicio15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese las horas trabajadas: ");
        double horas = sc.nextDouble();
        System.out.print("Ingrese las unidades por hora: ");
        double unidadesHora = sc.nextDouble();
        System.out.print("Ingrese la eficiencia (%): ");
        double eficiencia = sc.nextDouble();

        double produccionTeorica = horas * unidadesHora;
        double produccionReal = produccionTeorica * (eficiencia / 100);
        double defectuosos = produccionReal * 0.03;
        double buenas = produccionReal - defectuosos;
        double perdida = defectuosos * 7.5;

        System.out.println("\n----- CONTROL DE PRODUCCIÓN -----");
        System.out.printf("Producción teórica: %.2f%n", produccionTeorica);
        System.out.printf("Producción real: %.2f%n", produccionReal);
        System.out.printf("Unidades defectuosas: %.2f%n", defectuosos);
        System.out.printf("Unidades buenas: %.2f%n", buenas);
        System.out.printf("Pérdida por defectos: %.2f%n", perdida);

        sc.close();
    }
}
