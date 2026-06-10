package Review4;

import java.util.*;
public class q1 {
    public static void main(String[] args) {
        Queue<String> q=new LinkedList<>();
        Scanner sc=new Scanner (System.in);
        while(true){
            System.out.println("1. Add Job");
            System.out.println("2. Process Job");
            System.out.println("3. Display Pending Jobs");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();
            switch(choice){
                case 1:
                    System.out.println("Enter job");
                    String jobName=sc.nextLine();
                    q.add(jobName);
                    break;

                case 2:
                    if(q.isEmpty()){
                        System.out.println("Queue is empty");
                        return;
                    }else{
                        System.out.println(q.poll());
                    }
                    break;

                case 3:
                    if(q.isEmpty()){
                        System.out.println("Queue is empty");
                        return;
                    }else{
                        System.out.println("Jobs :" + q);
                    }

                case 4:
                    System.out.println("Exit");
                    return;

                default:
                    System.out.println("Invalid choice");
            }



        }
    }
}
