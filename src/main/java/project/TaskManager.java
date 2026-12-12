package project;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;

public class TaskManager {
    Path path = Path.of("notes.json");
    ArrayList<Task> list = new ArrayList<>();

    public void writeFile() {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        String result = gson.toJson(list);
        try {
            Files.writeString(path, result);
        } catch (IOException e) {
            System.out.println("Ошибка:" + e.getMessage());
        }
    }

    public void readFile() {
        if (Files.exists(path)) {
            try (BufferedReader reader = Files.newBufferedReader(path)) {
                Gson gson = new GsonBuilder().setPrettyPrinting().create();
                String text = Files.readString(path);
                Type type = new TypeToken<ArrayList<Task>>(){}.getType();
                ArrayList<Task> tasks = gson.fromJson(text, type);
                list = tasks;
            } catch (IOException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    public int getInt(Scanner scanner) {
    while (true) {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Нужно ввести число, попробуйте ещё раз.");
        }
    }
}


    public void addTask(Scanner scanner) {
        String title = scanner.nextLine();
        Task task = new Task(title);
        list.add(task);
    }

    private Task findTask(int id) throws TaskNotFoundException {
        for (Task element : list) {
            if (element.getId() == id) {
                return element;
            }
        }
        throw new TaskNotFoundException("Задача с ID " + id + " не найдена.");
    }

    public void removeTask(Scanner scanner) {
        int id = getInt(scanner);
        try {
            Task task = findTask(id);
            list.remove(task);
            System.out.println("Успешно!");
        } catch (TaskNotFoundException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
    
    public void showTasks() {
        System.out.println("=-=-=-=-=-=-=-=-=-=-=-=");
        if (list.size() != 0) {
            for (Task element : list) {
                System.out.println(element.toString());
            }
        } else {
            System.out.println("Список задач пуст.");
        }
        System.out.println("=-=-=-=-=-=-=-=-=-=-=-=");
    }

    public void markDone(Scanner scanner) {
        int id = getInt(scanner);
        try {
            findTask(id).markDone();
        } catch (TaskNotFoundException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    public void countNotCompleted() {
        System.out.println("=-=-=-=-=-=-=-=-=-=-=-=");
        int count = 0;
        for (Task element : list) {
            if (element.getDone() == false) {
                count += 1;
            }
        }
        System.out.println("Количество невыполненных: " + count);
        System.out.println("=-=-=-=-=-=-=-=-=-=-=-=");
    }
}
