public class AgendaTest {

    public static void main(String[] args) {

        System.out.println("Iniciando pruebas de Agenda...");

        Agenda.agregarTarea("Estudiar GitHub Actions");

        if (Agenda.tareas.size() == 1) {
            System.out.println("✔ Test agregar tarea: OK");
        } else {
            System.out.println("✘ Test agregar tarea: FALLÓ");
        }

        Agenda.completarTarea(0);

        if (Agenda.completadas.get(0)) {
            System.out.println("✔ Test completar tarea: OK");
        } else {
            System.out.println("✘ Test completar tarea: FALLÓ");
        }

        Agenda.eliminarTarea(0);

        if (Agenda.tareas.size() == 0) {
            System.out.println("✔ Test eliminar tarea: OK");
        } else {
            System.out.println("✘ Test eliminar tarea: FALLÓ");
        }

        System.out.println("Pruebas finalizadas.");
    }
}