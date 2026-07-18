import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("""
            ===========================================
            |   SISTEMA DE MATRÍCULA - PUCE TEC       |
            |      Carrera de Desarrollo de Software  |
            ===========================================
            """);

        String nombreEstudiante = "";
        String materiaPrerrequisito = "Fundamentos de Programación";
        double notaPrerrequisito = 0.0;

        System.out.print("Ingrese el nombre del estudiante: ");
        nombreEstudiante = scanner.nextLine();

        System.out.print("¿Es estudiante de reingreso o arrastre? (S/N): ");
        String esReingresoONo = scanner.nextLine();

        String[] historialMaterias;

        if (esReingresoONo.equalsIgnoreCase("S")) {
            historialMaterias = new String[]{ materiaPrerrequisito };
            System.out.print("Ingrese la nota final obtenida en '" + materiaPrerrequisito + "' (0-10): ");
            String inputNota = scanner.nextLine();
            notaPrerrequisito = Double.parseDouble(inputNota);
        } else {
            System.out.println("-> Registrando como estudiante de Primer Semestre...");
            // SOLUCIÓN AL BUG: Inicializamos como un arreglo vacío para evitar el NullPointerException
            historialMaterias = new String[0];
        }

        System.out.println("\n--- MATERIA A SOLICITAR ---");
        System.out.println("Materia destino: [ Estructuras de Datos ] (Requisito: Haber aprobado Fundamentos con >= 7.0)");
        System.out.print("¿Desea solicitar el cupo para esta materia? (S/N): ");
        String solicitarCupo = scanner.nextLine();

        if (solicitarCupo.equalsIgnoreCase("S")) {
            boolean tienePrerrequisito = false;

            // Gracias a la inicialización vacía, este bucle se ejecuta de forma segura con 0 elementos para alumnos nuevos
            for (int i = 0; i < historialMaterias.length; i++) {
                if (historialMaterias[i].equals(materiaPrerrequisito)) {
                    tienePrerrequisito = true;
                }
            }

            String resultadoMatricula = switch (String.valueOf(tienePrerrequisito)) {
                case "true" -> {
                    if (notaPrerrequisito >= 7.0) {
                        yield "MATRÍCULA APROBADA: Cumple con el prerrequisito.";
                    } else {
                        yield "MATRÍCULA RECHAZADA: Reprobó el prerrequisito con " + notaPrerrequisito;
                    }
                }
                case "false" -> "MATRÍCULA RECHAZADA: No cuenta con el prerrequisito en su historial.";
                default -> "Error del sistema.";
            };

            System.out.println("\n[RESULTADO]: " + resultadoMatricula);

            // ====================================================================================================
            // FASE 3: NUEVA REGLA DE NEGOCIO (Selección de Tutor Académico)
            // ====================================================================================================
            if (resultadoMatricula.contains("APROBADA") && notaPrerrequisito == 10.0) {
                System.out.println("=".repeat(100));
                System.out.println("¡Felicidades! Ha sido seleccionado como Tutor de Programación del PUCE TEC para este semestre.");
                System.out.println("=".repeat(100));
            }

        } else {
            System.out.println("\nProceso finalizado. No se solicitaron materias de segundo nivel.");
        }
    }
}
