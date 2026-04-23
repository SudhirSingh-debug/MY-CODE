class find_missing_num {
    public static void main(String []args)
    {
        int[] nums1 = {8, 2, 4, 5, 3, 7, 1};
        
        for(int i=1; i<=nums1.length; i++)
        {
            boolean found = false;
            for(int j=0; j<nums1.length; j++)
            {
                if(nums1[j] == i)
                {
                    found = true;
                    break;
                }
            }
            if(!found)
            {
                System.out.print(i+" ");
            }
        }
    }
}