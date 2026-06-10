package Review4;

import java.util.*;

public class q2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Queue<String> q = new LinkedList<>();
        int capacity = 5;

        while (true) {
            System.out.println("1. Add Task");
            System.out.println("2. Complete Task");
            System.out.println("3. Display Tasks");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {

                case 1:
                    if (q.size() == capacity) {
                        System.out.println("Queue Full (Overflow)");
                    } else {
                        System.out.print("Enter task: ");
                        String task = sc.nextLine();
                        q.add(task);
                        System.out.println("Added: " + task);
                    }
                    break;

                case 2:
                    if (q.isEmpty()) {
                        System.out.println("Queue Empty (Underflow)");
                    } else {
                        System.out.println("Completed: " + q.poll());
                    }
                    break;

                case 3:
                    System.out.println("Tasks in Queue: " + q);
                    break;

                case 4:
                    System.out.println("Exit");
                    return;

                default:
                    System.out.println("Invalid");
            }
        }
    }
}