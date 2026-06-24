package Review6;

import java.util.*;

public class q4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n1 = sc.nextInt();
        int[] A = new int[n1];

        for(int i = 0; i < n1; i++) {
            A[i] = sc.nextInt();
        }

        int n2 = sc.nextInt();
        int[] B = new int[n2];

        for(int i = 0; i < n2; i++) {
            B[i] = sc.nextInt();
        }

        Set<Integer> setA = new HashSet<>();
        Set<Integer> setB = new HashSet<>();

        for(int num : A) setA.add(num);
        for(int num : B) setB.add(num);

        List<Integer> result = new ArrayList<>();

        for(int num : setA) {
            if(!setB.contains(num))
                result.add(num);
        }

        for(int num : setB) {
            if(!setA.contains(num))
                result.add(num);
        }

        System.out.println(result);
    }
}