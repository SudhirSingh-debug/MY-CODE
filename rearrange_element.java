public class rearrange_element {
    public static void main(String[] args) {
        
        int[] nums = {2, 4, 5, -1, -3, -4};
        int[] ans = new int[nums.length];
        int posit_index = 0;
        int negtiv_index = 1;

        for(int i=0; i<nums.length; i++)
        {
            if(nums[i]>0)
            {
                ans[posit_index] = nums[i];
                posit_index += 2;
            }
            else
            {
                ans[negtiv_index] = nums[i];
                negtiv_index += 2;
            }
        }

        for(int i=0; i<ans.length; i++)
        {
            System.out.print(ans[i]+" ");
        }
    }
}
