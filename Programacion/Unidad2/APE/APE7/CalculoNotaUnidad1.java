import java.util.Scanner;

public class CalculoNotaUnidad1 {
    public static void main(String[] args) {
        // activa el lector de teclado
        Scanner scanner = new Scanner(System.in);
        // Declaración de variables y constantes
        double notaIndividual, notaGrupal, notaFinalEval, promedio;// Double en Java es mas e>acto para el prom
        String nivelDesempeno = "";// para carteres ("")
        String estado = "";// Debe ir una a una el valor
        // Ingresar Datos
        System.out.print("Ingrese la nota de Evaluación Individual (valores permitidos 0 - 10): ");
        notaIndividual = scanner.nextDouble();
        System.out.print("Ingrese la nota de Trabajo Grupal (valores permitidos 0 - 10): ");
        notaGrupal = scanner.nextDouble();
        System.out.print("Ingrese la nota de Evaluación Final (valores permitidos 0 - 10): ");
        notaFinalEval = scanner.nextDouble();
        // System.out.print no salta de linea
        // Proceso
        // verifica el valor ingresado
        if ((notaIndividual < 0 || notaIndividual > 10) || (notaGrupal < 0 || notaGrupal > 10)
                || (notaFinalEval < 0 || notaFinalEval > 10)) {
            System.out.println("\nError: Todas las calificaciones deben estar entre 0 y 10.");
            scanner.close();
            System.exit(1);
        } else {
            promedio = (notaIndividual * 0.30) + (notaGrupal * 0.30) + (notaFinalEval * 0.40);

            // Valor de desempeño
            if (promedio >= 9.00) {
                nivelDesempeno = "Excelente";
            } else if (promedio >= 8.00) {
                nivelDesempeno = "Muy bueno";
            } else if (promedio >= 7.00) {
                nivelDesempeno = "Bueno";
            } else if (promedio >= 5.00) {
                nivelDesempeno = "Regular";
            } else {
                nivelDesempeno = "Deficiente";
            }
            // Estado (aprobado/reprobado)
            if (promedio < 7.00) {
                estado = "El estudiante requie rerefuerzo académico  ";
            } else if (promedio >= 9.00) {
                estado = "¡Felicitaciones! Rendimiento sobresaliente";
            }
            // Presentar
            System.out.printf("Evaluación Individual: %.2f\n", notaIndividual);
            System.out.printf("Trabajo Grupal: %.2f\n", notaGrupal);
            System.out.printf("Evaluación Final: %.2f\n", notaFinalEval);
            System.out.printf("Promedio Ponderado: %.2f\n", promedio);
            System.out.println("Nivel de Desempeño: " + nivelDesempeno);
            System.out.println("Estado Final: " + estado);
        } // printf permite controlar los decimales a emplear
          // Cerrar el scanner
        scanner.close();
    }
}
