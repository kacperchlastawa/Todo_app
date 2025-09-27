
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        TaskManager taskManager = new TaskManager();
        Scanner scanner = new Scanner(System.in);
        String filename = "tasks.txt";
        taskManager.loadFromFile(filename);

        while (true) { 
            System.out.println("\n--- Task Manager ---");
            System.out.println("1. Add Task");
            System.out.println("2. Remove Task");
            System.out.println("3. List Tasks");
            System.out.println("4. Save Tasks to File");
            System.out.println("5. Load Tasks from File");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1 -> {
                    System.out.print("Enter task description: ");
                    String description = scanner.nextLine();
                    taskManager.addTask(description);
                    System.out.println("Task added.");  
        }
                case 2 -> {
                    System.out.print("Enter task ID to remove: ");
                    int taskId = scanner.nextInt();
                    taskManager.removeTask(taskId);
                }
                case 3 -> {
                    System.out.println("\n--- Task List ---");
                    taskManager.listTasks();
                }
                case 4 -> {
 
                    taskManager.saveToFile(filename);
                    System.out.println("Tasks saved to " + filename);
                }
                case 5 -> {

                    taskManager.loadFromFile(filename);
                    System.out.println("Tasks loaded from " + filename);
                }
                case 6 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
        }


    }

    
}



















