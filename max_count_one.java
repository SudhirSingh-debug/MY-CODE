class max_count_one {
    public static void main(String []args)
    {
        int[] nums = {1, 1, 0, 0, 1, 1, 1, 0};
        int count = 0;
        int one_count = 0;

        for(int i=0; i<nums.length; i++)
        {
            if(nums[i] == 1)
            count++;
            else
            count=0;

            one_count = Math.max(one_count,count);
        }
        System.out.print(one_count);
    }
}