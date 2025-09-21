import java.util.Scanner;

public class SimpleTasks {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Tasks and completion status
        String[] tasks = {"Brush teeth", "Drink 8 glasses of water", "Take a 10-minute walk"};
        boolean[] completed = {false, false, false};

        boolean running = true;

        while (running) {
            System.out.println("\n=== Daily To-Do List ===");
            for (int i = 0; i < tasks.length; i++) {
                String status = completed[i] ? "[X]" : "[ ]";
                System.out.println((i + 1) + ". " + status + " " + tasks[i]);
            }

            System.out.println("\nMenu:");
            System.out.println("1. Mark task as complete");
            System.out.println("2. Quit");
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();

            if (choice == 1) {
                System.out.print("Enter task number to complete: ");
                int taskNum = scanner.nextInt();
                if (taskNum > 0 && taskNum <= tasks.length) {
                    completed[taskNum - 1] = true;
                    System.out.println("Task marked complete!");
                } else {
                    System.out.println("Invalid task number.");
                }
            } else if (choice == 2) {
                running = false;
                System.out.println("Good job today! Program ending...");
            } else {
                System.out.println("Invalid choice, try again.");
            }
        }

        scanner.close();
    }
}
