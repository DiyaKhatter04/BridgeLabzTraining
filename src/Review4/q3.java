package Review4;

//understood the concept to solve the problem but couldn't implement it

import java.util.*;

public class q3 {
    public static void main(String[] args) {
        char[] tasks = {'A','A','A','B','B','B'};
        int n = 2;

        int[] freq = new int[26];
        for (char c : tasks) {
            freq[c - 'A']++;
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        for (int f : freq) {
            if (f > 0) pq.add(f);
        }

        int time = 0;

        while (!pq.isEmpty()) {
            List<Integer> list = new ArrayList<>();
            int cycle = n + 1;

            while (cycle > 0 && !pq.isEmpty()) {
                int count = pq.poll();
                if (count > 1) list.add(count - 1);

                time++;
                cycle--;
            }

            for (int x : list) {
                pq.add(x);
            }

            if (!pq.isEmpty()) {
                time += cycle; // idle time
            }
        }

        System.out.println(time);
    }
}