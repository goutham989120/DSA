import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
public class threeSum {
    public List<List<Integer>> threeSum(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();
        int n = nums.length;
            for(int i = 0; i < n; i++) {
                for(int j = i+1; j < n; j++) {
                    for(int k = j+1; k < n; k++) {
                        if(nums[i] + nums[j] + nums[k] == 0) {
                            int a = nums[i];
                            int b = nums[j];
                            int c = nums[k];

                            if(a > b) {
                                int temp = a;
                                a = b;
                                b = temp;
                            }
                            if(a > c) {
                                int temp = a;
                                a = c;
                                c = temp;
                            }
                            if(b > c) {
                                int temp = b;
                                b = c;
                                c = temp;
                            }

                            List<Integer> triplet = new ArrayList<>();
                            triplet.add(a);
                            triplet.add(b);
                            triplet.add(c);

                            if(!contains(result, triplet)) {
                                result.add(triplet);
                            }
                        }
                    }
                }
            } return result;
        }

        public boolean contains(List<List<Integer>> result, List<Integer> triplet) {
            for(int i = 0; i < result.size(); i++) {
                List<Integer> curr = result.get(i);

                if(curr.get(0) == triplet.get(0) &&
                curr.get(1) == triplet.get(1) &&
                curr.get(2) == triplet.get(2)) {
                    return true;
                }
             } return false;
        }
 public static void main(String[] args) {

        Solution s = new Solution();

        int[] nums = {-1, 0, 1, 2, -1, -4};

        List<List<Integer>> result = s.threeSum(nums);

        // Print result
        for (int i = 0; i < result.size(); i++) {
            List<Integer> triplet = result.get(i);

            System.out.print("[ ");
            for (int j = 0; j < triplet.size(); j++) {
                System.out.print(triplet.get(j) + " ");
            }
            System.out.println("]");
        }
    }
}
