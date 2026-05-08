package Review1;

import java.util.*;

class q2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");

        int n = sc.nextInt();

        // Upper Part
        for(int i = 1; i <= n; i++) {

            for(int s = 1; s <= n - i; s++) {
                System.out.print(" ");
            }

            for(int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }

            System.out.println();
        }

        // Lower Part
        for(int i = n - 1; i >= 1; i--) {

            for(int s = 1; s <= n - i; s++) {
                System.out.print(" ");
            }

            for(int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }

            System.out.println();
        }

        sc.close();
    }
}


//import java.util.*;
//class Pattern{
//    public static void main(String []args){
//        Scanner sc=new Scanner(System.in);
//        int n=sc.nextInt():
//        for(int i=1;i<=n;i++){
//            for(inr s=1;s<n-1;s++){
//                System.out.println(' ');
//            }
//            for(int j=1;j<2*i-1;j++){
//                System.out.println("*");
//            }
//        }
//        for(int i=n-1;i<=1;i--){
//            for(inr s=1;s<n-1;s++){
//                System.out.println(' ');
//            }
//            for(int j=1;j<2*i-1;j++){
//                System.out.println("*");
//            }
//        }
//
//    }
//}