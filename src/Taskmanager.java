import java.util.ArrayList;
import java.util.Scanner;

class Task {
    int id;
    String title;
    boolean completed;

    Task(int id, String title) {
        this.id = id;
        this.title = title;
        this.completed = false;
    }

    void display() {
        String status = completed ? "Completed" : "Pending";
        System.out.println(id + ". " + title + " [" + status + "]");
    }
}

public class Taskmanager {

    static ArrayList<Task> tasks = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== TASK MANAGER =====");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Complete Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");

            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    addTask();
                    break;

                case 2:
                    viewTasks();
                    break;

                case 3:
                    completeTask();
                    break;

                case 4:
                    deleteTask();
                    break;

                case 5:
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    static void addTask() {

        System.out.print("Enter task title: ");
        String title = scanner.nextLine();

        int id = tasks.size() + 1;

        Task task = new Task(id, title);
        tasks.add(task);

        System.out.println("Task added successfully!");
    }

    static void viewTasks() {

        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        System.out.println("\n----- YOUR TASKS -----");

        for (Task task : tasks) {
            task.display();
        }
    }

    static void completeTask() {

        System.out.print("Enter task ID: ");
        int id = scanner.nextInt();

        for (Task task : tasks) {

            if (task.id == id) {
                task.completed = true;
                System.out.println("Task marked as completed!");
                return;
            }
        }

        System.out.println("Task not found.");
    }

    static void deleteTask() {

        System.out.print("Enter task ID: ");
        int id = scanner.nextInt();

        for (Task task : tasks) {

            if (task.id == id) {
                tasks.remove(task);
                System.out.println("Task deleted!");
                return;
            }
        }

        System.out.println("Task not found.");
    }
}