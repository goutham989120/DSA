import java.util.*;
public class OptimizedThreeSum {
    public List<List<Integer>> optThreeSum(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);

        for(int i = 0; i < nums.length; i++) {
            int j = i +1, k = nums.length - 1;
            
            if(i > 0 && nums[i] == nums[i-1]) {
                continue;
            }

            while(j < k) {
                int sum = nums[i] + nums[j] + nums[k];
                if(sum < 0) {
                    j++;
                } else if(sum > 0) {
                    k--;
                } else {
                    List<Integer> triplet = new ArrayList<>();
                    triplet.add(nums[i]);
                    triplet.add(nums[j]);
                    triplet.add(nums[k]);
                    result.add(triplet);
                    j++;
                    k--;

                    while(j < k && nums[j] == nums[j-1]) {
                        j++;
                    }
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        OptimizedThreeSum solution = new OptimizedThreeSum();
        int[] nums = {-1, 0, 1, 2, -1, -4};
        List<List<Integer>> triplets = solution.optThreeSum(nums);
        System.out.println(triplets);
    }

} 