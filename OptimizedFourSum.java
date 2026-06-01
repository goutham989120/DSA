import java.util.*;
public class OptimizedFourSum {
    public List<List<Integer>> optFourSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        for(int i = 0; i < nums.length; i++) {
            if(i > 0 && nums[i] == nums[i-1]) continue;
            for(int j = i+1; j < nums.length; j++) {
                if(j > i+1 && nums[j] == nums[j-1]) continue;
                int p = j+1, q = nums.length-1;
                while(p < q) {
                    long sum = (long) nums[i] + nums[j] + nums[p] + nums[q];
                    if(sum < target) {
                        p++;
                    } else if(sum > target) {
                        q--;
                    } else {
                        List<Integer> quad = new ArrayList<>();
                        quad.add(nums[i]);
                        quad.add(nums[j]);
                        quad.add(nums[p]);
                        quad.add(nums[q]);
                        result.add(quad);
                        p++;
                        q--;
                        while(p < q && nums[p] == nums[p-1]) p++;
                        while(p < q && nums[q] == nums[q+1]) q--;

                        }
                    }
            }
        } return result;
    }

    public static void main(String[] args) {
        OptimizedFourSum opt = new OptimizedFourSum();
        int[] nums = {1, 1, 0, -1, -1, 0, -2, 2};
        int target = 0;
        List<List<Integer>> result = opt.optFourSum(nums, target);
        System.out.println(result);

    }

}
