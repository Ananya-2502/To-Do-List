import java.util.ArrayList;
import java.util.Scanner;

public class ToDoList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> tasks = new ArrayList<String>();
        int choice = 0;
        System.out.println();
        while (choice != 4) {
            System.out.println("1. Add Task");

        System.out.println("2. View Tasks");
        System.out.println("3. Remove Task");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 

            if (choice == 1) {
                System.out.print("Enter task: ");
                String task = sc.nextLine();
                tasks.add(task);
                System.out.println("Task added.");
            } 
            
        else if (choice == 2) {
                System.out.println("Your Tasks:");
                for (int i = 0; i < tasks.size(); i++) {
                    System.out.println((i + 1) + ". " + tasks.get(i));
                }
            } 
            
            else if (choice == 3) {
                System.out.print("Enter task number to remove: ");
                int taskNum = sc.nextInt();
                if (taskNum > 0 && taskNum <= tasks.size()) {
                    tasks.remove(taskNum - 1);
                    System.out.println("Task removed.");
                } 
                else {
                    System.out.println("Invalid task no.");
                }
            } 
            else if (choice == 4) {
                System.out.println("Exiting...");
            } 
            else {
                System.out.println("Invalid choice!");
            }
        }
        System.out.println();

        sc.close();
        //return;
    }
}
