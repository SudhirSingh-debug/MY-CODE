

public class majaority_element {
    public static void main(String[] args) {
        int[] nums = {7, 0, 0, 1, 7, 7, 2, 7, 7};

    
        int el = 0;
        int count = 0;

        for(int i=0; i<nums.length; i++)
        {
            if(count == 0)
            {
                count++;
                el = nums[i];
            }
            else if(el == nums[i])
            {
                count++;
            }
            else {
                count--;
            }
        }

        int new_count = 0;
        for(int i=0; i<nums.length; i++)
        {
            if(el == nums[i])
                new_count++;
        }

        if(new_count>=nums.length/2)
            System.out.println(el);
        else
            System.out.println("no number");
    }
}
