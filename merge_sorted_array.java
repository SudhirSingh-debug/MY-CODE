
import java.util.Vector;



class merge_sorted_array{
    public static void main(String []args)
    {
        int[] nums2 = {1, 2, 3, 4, 5};
        int[] nums1 = {1, 2, 7};

        int n1 = nums1.length;
        int n2 = nums2.length;

        Vector<Integer> ans = new Vector<>();

        int j=0;
        int k=0;

        while(j<n1 && k<n2)
        {
            if(nums1[j] == nums2[k])
            {
                ans.add(nums1[j]);
                j++;
                k++;
            }
            else if(nums1[j]<nums2[k])
            {
                ans.add(nums1[j]);
                j++;
            }
            else {
                ans.add(nums2[k]);
                k++;
            }
        }
        //System.out.println("i= "+i+"  j="+j+"  k="+k);

        if(j == n1)
        {
            for(int m=k; m<nums2.length; m++)
            {
                ans.add(nums2[k]);
            }
        }
        else
        {
            for(int m=j; m<nums1.length; m++)
            {
                ans.add(nums1[m]);
            }
        }
        
        System.out.print(ans);
    }
}