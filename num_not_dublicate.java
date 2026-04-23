class num_not_dublicate {
    public static void main(String[] args) {
        int[]  nums = {1, 2, 2, 4, 3, 1, 4};

        /* for(int i=0; i<nums.length; i++)
        {
            int count = 0;
            for(int j=0; j<nums.length; j++)
            {
                if(nums[i] == nums[j])
                    count++;
            }
            if(count == 1)
            {
                System.out.println(nums[i]);
            }
        } */


            int xor = 0;

            for(int i=0; i<nums.length; i++)
            {
                xor ^= nums[i];
            }

            System.out.println(xor);
    }
}