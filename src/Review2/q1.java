package Review2;

class q1 {
    public boolean containsDuplicate(int[] nums) {
        int n=nums.length;
        boolean flag=false;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(nums[i]==nums[j]){
                    flag=true;

                    i++;
                    j++;
                    break;
                }
            }
        }
        return flag;
    }
}

//time limit exceed
//class Solution {
//    public boolean containsDuplicate(int[] nums) {
//        Arrays.sort(nums);
//        for (int i = 0; i < nums.length - 1; i++) {
//            if (nums[i] == nums[i+1]) {
//                return true;
//            }
//        }
//        return false;
//    }
//}
