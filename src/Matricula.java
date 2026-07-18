import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        boolean continuar = true;

        System.out.println("""
            ===========================================
            |   SISTEMA DE MATRÍCULA - PUCE TEC       |
            |      Carrera de Desarrollo de Software  |
            ===========================================
            """);

        while (continuar) {
            String nombreEstudiante = "";
            String materiaPrerrequisito = "Fundamentos de Programación";
            double notaPrerrequisito = 0.0;

            while (true) {
                System.out.print("Ingrese el nombre del estudiante: ");
                nombreEstudiante = scanner.nextLine().trim();

                if (nombreEstudiante.isEmpty()) {
                    System.out.println("[ERROR] El nombre no puede estar vacío. Por favor, ingrese un nombre.");
                } else if (nombreEstudiante.matches(".*\\d.*")) {
                    System.out.println("[ERROR] El nombre no puede contener números. Por favor, ingrese un nombre válido.");
                } else {
                    break; // Nombre válido, salimos del bucle de validación
                }
            }

            //Validacion
            String esReingresoONo = "";
            while (true) {
                System.out.print("¿Es estudiante de reingreso o arrastre? (S/N): ");
                esReingresoONo = scanner.nextLine().trim();

                if (esReingresoONo.equalsIgnoreCase("S") || esReingresoONo.equalsIgnoreCase("N")) {
                    break; // Opción válida, salimos del bucle de validación
                }
                System.out.println("[ERROR] Por favor, ingrese una de las dos opciones válidas: S (Sí) o N (No).");
            }

            String[] historialMaterias;

            if (esReingresoONo.equalsIgnoreCase("S")) {
                historialMaterias = new String[]{ materiaPrerrequisito };


                while (true) {
                    System.out.print("Ingrese la nota final obtenida en '" + materiaPrerrequisito + "' (0-10): ");
                    String inputNota = scanner.nextLine().trim();

                    try {
                        int notaEntera = Integer.parseInt(inputNota);


                        if (notaEntera >= 0 && notaEntera <= 10) {
                            notaPrerrequisito = (double) notaEntera;
                            break;
                        } else {
                            System.out.println("[ERROR] La nota debe estar en el rango de 0 a 10.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("[ERROR] Ingrese únicamente números enteros. No se admiten decimales ni otros caracteres.");
                    }
                }

            } else {
                System.out.println("-> Registrando como estudiante de Primer Semestre...");
                historialMaterias = new String[0];
            }

            System.out.println("\n--- MATERIA A SOLICITAR ---");
            System.out.println("Materia destino: [ Estructuras de Datos ] (Requisito: Haber aprobado Fundamentos con >= 7.0)");

            String solicitarCupo = "";
            while (true) {
                System.out.print("¿Desea solicitar el cupo para esta materia? (S/N): ");
                solicitarCupo = scanner.nextLine().trim();

                if (solicitarCupo.equalsIgnoreCase("S") || solicitarCupo.equalsIgnoreCase("N")) {
                    break; // Opción válida, salimos del bucle
                }
                System.out.println("[ERROR] Por favor, ingrese una de las dos opciones válidas: S (Sí) o N (No).");
            }

            if (solicitarCupo.equalsIgnoreCase("S")) {
                boolean tienePrerrequisito = false;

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
                            yield "MATRÍCULA RECHAZADA: Reprobó el prerrequisito con " + (int)notaPrerrequisito;
                        }
                    }
                    case "false" -> "MATRÍCULA RECHAZADA: No cuenta con el prerrequisito in su historial.";
                    default -> "Error del sistema.";
                };

                System.out.println("\n[RESULTADO]: " + resultadoMatricula);

                if (resultadoMatricula.contains("APROBADA") && notaPrerrequisito == 10.0) {
                    System.out.println("=".repeat(100));
                    System.out.println("¡Felicidades! Ha sido seleccionado como Tutor de Programación del PUCE TEC para este semestre.");
                    System.out.println("=".repeat(100));
                }

            } else {
                System.out.println("\nProceso de solicitud cancelado para este estudiante.");
            }


            System.out.println("\n" + "-".repeat(50));
            String respuesta = "";
            while (true) {
                System.out.print("¿Desea ingresar el nombre de otro estudiante? (S/N): ");
                respuesta = scanner.nextLine().trim();

                if (respuesta.equalsIgnoreCase("S") || respuesta.equalsIgnoreCase("N")) {
                    break; // Opción válida
                }
                System.out.println("[ERROR] Por favor, ingrese una de las dos opciones válidas: S (Sí) o N (No).");
            }
            System.out.println("-".repeat(50) + "\n");

            if (!respuesta.equalsIgnoreCase("S")) {
                continuar = false;
            }
        }

        System.out.println("Proceso de matriculación finalizado. ¡Gracias!");
        scanner.close();
    }
}