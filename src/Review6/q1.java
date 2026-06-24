package Review6;

import java.util.*;

public class q1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] nums = new int[n];

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        Map<Integer, String> map = new HashMap<>();

        for (int i = 0; i < n; i++) {

            for (int j = i + 1; j < n; j++) {

                int sum = nums[i] + nums[j];

                String currentPair =
                        "(" + nums[i] + "," + nums[j] + ")";

                if (map.containsKey(sum)) {

                    System.out.println(map.get(sum)
                            + " and "
                            + currentPair);

                    return;
                }

                map.put(sum, currentPair);
            }
        }

        System.out.println("No pairs found");
    }
}


