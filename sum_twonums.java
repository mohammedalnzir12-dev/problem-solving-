import java.util.HashMap;
import java.util.Map;
class Solution {
    public int[] twoSum(int[] nums, int target) {
        int comp;
        int [] result= new int[2];
        Map<Integer,Integer> temp =new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            temp.put(nums[i],i);
        }
        for(int x=0;x<nums.length;x++)
        {
            comp=target-nums[x];
            if(temp.containsKey(comp) && temp.get(comp)!= x)
            {
                
                result[0]=x;
                result[1]=temp.get(comp);
                return result;

            }
        }

   return new int[] {};}
}