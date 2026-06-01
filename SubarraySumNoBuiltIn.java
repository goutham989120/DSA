import java.util.HashMap;

public class SubarraySumNoBuiltIn {

    public static int subarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int sum = 0;
        int count = 0;

        map.put(0,1);
        
        for(int num = 0; num < nums.length; num++) { //for(int num : nums)
        sum = sum + nums[num];

        // check if (sum - k) exists
        if(map.containsKey(sum - k)) {
            count = count + map.get(sum - k);
        }
        int currentCount;
        if (map.containsKey(sum)) {
            currentCount = map.get(sum);
        } else {
            currentCount = 0;
        }

        map.put(sum, currentCount + 1);

        // map.put(sum, map.getOrDefault(sum, 0) + 1);
       
        // System.out.println("Map value is : " + map.get(sum));
        System.out.println("Current Map:");
        for (HashMap.Entry<Integer, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
}
        }
        return count;
    }

    public static void main(String[] args) {
        int[] nums = {9, 4, 20, 3, 10, 5};
        int k = 33;
        int result = subarraySum(nums, k);
        System.out.println("Number of subarrays with sum " + result); // Output: 2
    }
    
}
