import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el número de horas trabajadas: ");
        double horas = sc.nextDouble();
        System.out.print("Ingrese el precio por hora: ");
        double precioHora = sc.nextDouble();

        double horasNormales = Math.min(horas, 40);
        double horasExtra = Math.max(horas - 40, 0);

        double salarioBruto = (horasNormales * precioHora) + (horasExtra * precioHora * 1.5);
        double seguro = salarioBruto * 0.12;
        double impuestos = salarioBruto * 0.15;
        double liquido = salarioBruto - seguro - impuestos;

        System.out.println("\n----- NÓMINA -----");
        System.out.printf("Salario Bruto: %.2f%n", salarioBruto);
        System.out.printf("Seguro (12%%): %.2f%n", seguro);
        System.out.printf("Impuestos (15%%): %.2f%n", impuestos);
        System.out.printf("Salario Líquido: %.2f%n", liquido);

        sc.close();
    }
}
