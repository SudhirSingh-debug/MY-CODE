import java.util.ArrayList;
import java.util.Collections;

public class leaders_in_array {
    public static void main(String[] args) {
        int[] nums = {1, 2, 5, 3, 1, 2};

        ArrayList<Integer> ans = new ArrayList<>();

        int max = nums[nums.length-1];
        ans.add(max);

        for(int i=nums.length-2; i>=0; i--)
        {
            if(nums[i]>max)
            {
                max=nums[i];
                ans.add(max);
            }
        }

        Collections.reverse(ans);

        System.out.println(ans);
    }
}
