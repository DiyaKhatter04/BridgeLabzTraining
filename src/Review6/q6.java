package Review6;
import java.util.*;

public class q6 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] nums = new int[n];

        for(int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        int low = 0;
        int mid = 0;
        int high = n - 1;

        while(mid <= high) {

            if(nums[mid] == 0) {

                int temp = nums[low];
                nums[low] = nums[mid];
                nums[mid] = temp;

                low++;
                mid++;
            }
            else if(nums[mid] == 1) {
                mid++;
            }
            else {

                int temp = nums[mid];
                nums[mid] = nums[high];
                nums[high] = temp;

                high--;
            }
        }

        System.out.println(Arrays.toString(nums));
    }
}


//sorting technique
//for (int i = 0; i < n - 1; i++) {
//
//boolean swapped = false;
//
//    for (int j = 0; j < n - i - 1; j++) {
//
//        if (nums[j] > nums[j + 1]) {
//int temp = nums[j];
//nums[j] = nums[j + 1];
//nums[j + 1] = temp;
//swapped = true;
//        }
//        }
//
//        if (!swapped) {
//        break;
//        }
//        }