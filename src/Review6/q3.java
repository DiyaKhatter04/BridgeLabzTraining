package Review6;

import java.util.*;

public class q3 {


    public static int longestSubstring(String s) {

        Set<Character> set = new HashSet<>();

        int l = 0;
        int length = 0;

        for (int r = 0; r < s.length(); r++) {

            while (set.contains(s.charAt(r))) {
                set.remove(s.charAt(l));
                l++;
            }

            set.add(s.charAt(r));

            length = Math.max(length, r - l + 1);
        }

        return length;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(longestSubstring(s));
    }
}