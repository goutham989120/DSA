public class findDup {
    
    public int findDuplicate(int[] nums) {
        // Step 1 : Detect cycle
        int slow = nums[0];
        int fast = nums[0];

        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while(slow != fast);

        // Step 2 : Find cycle start (duplicate)

        slow = nums[0];

        while(slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }

        return slow;
    }

    public static void main(String[] args) {
        int nums[] = {3,1,3,4,2};
        findDup fd = new findDup();
        System.out.println("Duplicate element is :" + fd.findDuplicate(nums)); 
    }

}
