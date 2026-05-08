package Review1;

import java.util.*;

class q4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");

        String str = sc.nextLine();

        int count = 0;

        for(int i = 0; i < str.length(); i++) {

            if(str.charAt(i) != ' ' &&
                    (i == 0 || str.charAt(i - 1) == ' ')) {

                count++;
            }
        }

        System.out.println("Number of words = " + count);

        sc.close();
    }
}

//import java.util.*;
//class Stringproblem{
//    public static void main(String[] args){
//        Scanner sc=new Scanner(Sysytem.in);
//        String str=sc.next();
//        int count=0;
//        for(int i=0;i<str.length();i++){
//            if(str.charAt(i)!=' ' && (i==0|| str.charAt[i-1]=' ')){
//                count++;
//            }
//            System.out.println(count);
//        }
