package Review3;

import java.util.List;

public class q4 {
    public static int subrraySum(List<Integer> list, int k){
        int count=0;
        for(int i=0;i<list.size();i++){
            int sum=0;
            for(int j=i;j<list.size();j++){
                sum+=list.get(j);

                if(sum==k){
                    count++;
                }
            }
        }
        return count;
    }

}

