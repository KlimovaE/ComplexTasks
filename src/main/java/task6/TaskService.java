package task6;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TaskService <T> {
    //методы для добавления, удаления и поиска задач.
    //Методы для фильтрации задач по статусу и приоритету, а также сортировка задач по дате.

    private List<Task<T>> tasks = new ArrayList<>();

    public List<Task<T>> getTasks(){
        return tasks;
    }

    public void addTask(Task<T> task) {

        if(task.getId() == null) {
            throw new IllegalArgumentException("Значение id не может быть null");
        }

        if (task.getStatus() == null) {
            throw new IllegalArgumentException("Значение статуса не может быть null");
        }

        if(task.getDate() == null) {
            throw new IllegalArgumentException("Значение даты не может быть null");
        }

        for(Task<T> t: tasks) {
            if(t.getId().equals(task.getId())) {
                System.out.println("Задача с id " + task.getId() +  " уже существует");
                return;
            }
        }
        tasks.add(task);
        System.out.println("Добавлена новая задача " + task);
    }

    public synchronized void removeTask(T id) {
        //[(1, new, 1, 01/01/2025), (2, process, 2, 01/01/2025)]

        boolean removeResult = tasks.removeIf(tTask -> tTask.getId().equals(id));

        if(removeResult) {
            System.out.println("Удалена задача с id " + id);
        } else {
            System.out.println("Не найдена задача с id" + id);
        }
    }

    public List<Task<T>> getTasksByStatus(String status) {
        return tasks.stream()
                .filter(task -> task.getStatus().equalsIgnoreCase(status))
                .toList();

    }

    public List<Task<T>> getTasksByPriority(int priority) {
        return tasks.stream()
                .filter(task-> task.getPriority() == priority)
                .toList();
    }

    public List<Task<T>> sortTasksByDateOldFirst() {
        return tasks.stream()
                .sorted((Comparator.comparing(Task<T>:: getDate)))
                .toList();
    }

    public List<Task<T>> sortTasksByDateNewFirst() {
        return tasks.stream()
                .sorted((Comparator.comparing(Task<T>:: getDate).reversed()))
                .toList();
    }

}
