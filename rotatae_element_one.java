

class rotatae_element_one{
    public static void main(String []args)
    {
        int[] nums = {1, 2, 3, 4, 5};

        int k = 4;

        for(int j=0; j<k; j++)
        {
            int temp = nums[0];
            //System.out.println(temp);

            for(int i=1; i<nums.length; i++)
            {
                nums[i-1] = nums[i];
            }
            nums[nums.length-1] = temp;    
        }

        for(int num:nums)
        System.out.print(num);
    }
}