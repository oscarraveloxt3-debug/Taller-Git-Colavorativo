package app;

public class Main {

    public static void main(String[] args) {
        AdministradorDeTareas manager = new AdministradorDeTareas();

        manager.addTarea("Estudiar Git");
        manager.addTarea("Crear ramas");
        manager.addTarea("Hacer un Pull Request");

        System.out.println("📌 Lista de tareas:");
        manager.listTasks();

        System.out.println("\n✔ Completando la tarea 1...");
        manager.completeTask(0);

        System.out.println("\n📌 Lista de tareas actualizada:");
        manager.listTasks();
    }
}
