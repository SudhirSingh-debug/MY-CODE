
import java.util.ArrayList;

class remove_dublicates{
    public static void main(String []args)
    {
        int[] nums = {1, 2, 3, 4, 5};

        ArrayList<Integer> list = new ArrayList<>();

        for(int i=0; i<nums.length; i++)
        {
            list.add(nums[i]);

            while(i+1<nums.length && nums[i] == nums[i+1])i++;
        }
        System.out.println(list.size());
        System.out.println(list);
    }
}