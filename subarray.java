public class subarray {
    public int subarraySum(int[] nums, int k) {
        int count = 0;
        for(int i = 0; i < nums.length; i++) {
            int sum = 0;
            for(int j = i; j < nums.length; j++) {
                sum = sum + nums[j];

                if(sum == k) count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[] nums = {9, 4, 20, 3, 10, 5};
        subarray sa = new subarray();
        int k = 33;
        int result = sa.subarraySum(nums,k);
        System.out.println("The result is :" + result);
    }
    
}
