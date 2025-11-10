import java.util.Scanner;

public class Ejercicio20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese los días trabajados: ");
        int diasTrabajados = sc.nextInt();
        System.out.print("Ingrese los días de ausencia: ");
        int diasAusencia = sc.nextInt();
        System.out.print("Ingrese los minutos totales de tardanza: ");
        int minutosTardanza = sc.nextInt();

        int diasTotales = diasTrabajados + diasAusencia;
        double porcentajeAsistencia = (double) diasTrabajados / diasTotales * 100;
        double descuentoAusencias = diasAusencia * 50;
        double descuentoTardanzas = minutosTardanza * 2;
        double salarioFinal = 1200 - descuentoAusencias - descuentoTardanzas;

        System.out.println("\n----- CONTROL DE ASISTENCIA -----");
        System.out.printf("Porcentaje de asistencia: %.2f%%%n", porcentajeAsistencia);
        System.out.printf("Descuento por ausencias: %.2f%n", descuentoAusencias);
        System.out.printf("Descuento por tardanzas: %.2f%n", descuentoTardanzas);
        System.out.printf("Salario final: %.2f%n", salarioFinal);

        sc.close();
    }
}
