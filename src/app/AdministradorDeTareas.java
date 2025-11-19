package app;

import java.util.ArrayList;
import java.util.List;

public class AdministradorDeTareas {

    private List<Tarea> tareas = new ArrayList<>();

    public void addTarea(String description) {
        tareas.add(new Tarea(description));
    }

    public void listTasks() {
        for (int i = 0; i < tareas.size(); i++) {
            Tarea t = tareas.get(i);
            System.out.println((i + 1) + ". " + t.getDescription() +
                    (t.isCompleted() ? " (completada)" : ""));
        }
    }

    public void completeTask(int index) {
        if (index >= 0 && index < tareas.size()) {
            tareas.get(index).complete();
        } else {
            System.out.println("Índice inválido");
        }
    }
}
