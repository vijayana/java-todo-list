import java.util.Scanner;
import java.util.ArrayList;
import java.io.*;

public class TodoList {
    static Scanner scanner = new Scanner(System.in);
    static ArrayList<Task> tasks = new ArrayList<>();
    static String FILE = "tasks.txt";

    public static void loadFromFile() {
        try {
            BufferedReader reader = new BufferedReader(new FileReader(FILE));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 2) {
                    tasks.add(new Task(parts[0], parts[1].equals("true")));
                } else {
                    tasks.add(new Task(line));
                }
            }
            reader.close();
        } catch (IOException e) {
        }
    }

    public static void saveToFile() {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter(FILE));
            for (Task t : tasks) {
                writer.println(t.name + "|" + t.isDone);
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Error saving: " + e.getMessage());
        }
    }

    public static void showAll() {
        System.out.println("--- Your Tasks ---");
        if (tasks.isEmpty()) {
            System.out.println("No tasks yet!");
            return;
        }
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    }

    public static void main(String[] args) {
        loadFromFile();

        while (true) {
            System.out.println("\n=== TO-DO MENU ===");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Mark as Done");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.print("Choose: ");
            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                System.out.print("Enter task: ");
                String name = scanner.nextLine();
                if (name.trim().isEmpty()) {
                    System.out.println("Task cannot be empty!");
                    continue;
                }
                tasks.add(new Task(name));
                System.out.println("Added: " + name);
            } else if (choice.equals("2")) {
                showAll();
            } else if (choice.equals("3")) {
                showAll();
                System.out.print("Enter task number to mark done: ");
                int num = Integer.parseInt(scanner.nextLine());
                tasks.get(num - 1).isDone = true;
                System.out.println("Marked as DONE ✅");
            } else if (choice.equals("4")) {
                showAll();
                System.out.print("Enter task number to delete: ");
                int num = Integer.parseInt(scanner.nextLine());
                Task removed = tasks.remove(num - 1);
                System.out.println("Deleted: " + removed.name);
            } else if (choice.equals("5")) {
                saveToFile();
                System.out.println("Saved! Bye 👋");
                break;
            } else {
                System.out.println("Invalid choice!");
            }
        }
        scanner.close();
    }
}
