import java.util.ArrayList;
import java.util.Scanner;

public class Agenda {

    static ArrayList<String> tareas = new ArrayList<>();
    static ArrayList<Boolean> completadas = new ArrayList<>();

    public static void agregarTarea(String tarea) {
        tareas.add(tarea);
        completadas.add(false);
    }

    public static void listarTareas() {
        if (tareas.isEmpty()) {
            System.out.println("No hay tareas registradas.");
            return;
        }

        for (int i = 0; i < tareas.size(); i++) {
            String estado = completadas.get(i) ? "[✓]" : "[ ]";
            System.out.println((i + 1) + ". " + estado + " " + tareas.get(i));
        }
    }

    public static void completarTarea(int index) {
        if (index >= 0 && index < completadas.size()) {
            completadas.set(index, true);
        }
    }

    public static void eliminarTarea(int index) {
        if (index >= 0 && index < tareas.size()) {
            tareas.remove(index);
            completadas.remove(index);
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n===== ORGANIZADOR DE TAREAS =====");
            System.out.println("1. Agregar tarea");
            System.out.println("2. Listar tareas");
            System.out.println("3. Marcar tarea como completada");
            System.out.println("4. Eliminar tarea");
            System.out.println("5. Salir");
            System.out.print("Seleccione opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("Ingrese la tarea: ");
                    String tarea = scanner.nextLine();
                    agregarTarea(tarea);
                    break;

                case 2:
                    listarTareas();
                    break;

                case 3:
                    System.out.print("Número de tarea: ");
                    completarTarea(scanner.nextInt() - 1);
                    break;

                case 4:
                    System.out.print("Número de tarea: ");
                    eliminarTarea(scanner.nextInt() - 1);
                    break;

            }

        } while (opcion != 5);

        scanner.close();
    }
}