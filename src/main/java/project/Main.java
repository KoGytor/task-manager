package project;
import java.util.Scanner;

public class Main {
    public static void Menu() {
        System.out.println("===Менеджер задач===");
        System.out.println("1. Добавить задачу");
        System.out.println("2. Показать задачи");
        System.out.println("3. Отметить выполненной");
        System.out.println("4. Удалить задачу");
        System.out.println("5. Сохранить в файл");
        System.out.println("6. Количество невыполненных задач");
        System.out.println("0. Выйти");
        System.out.print("Введите номер операции: ");
    }

    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        manager.readFile();
        Scanner scanner = new Scanner(System.in);
        int choice;
        do {
            Menu();
            choice = manager.getInt(scanner);
            switch (choice) {
                case 1 -> manager.addTask(scanner);
                case 2 -> manager.showTasks();
                case 3 -> manager.markDone(scanner);
                case 4 -> manager.removeTask(scanner);
                case 5 -> manager.writeFile();
                case 6 -> manager.countNotCompleted();
            }
        } while (choice != 0);
        manager.writeFile();
    }  
}
