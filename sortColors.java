import java.util.Arrays;

public class sortColors {
    public void sortColors(int[] nums) {
        int count0 = 0;
        int count1 = 0;
        int count2 = 0;

        for(int i = 0; i < nums.length; i++) {
            if(nums[i] == 0) {
                count0++;
            } else if(nums[i] == 1) {
                count1++;
            } else {
                count2++;
            }
        } 
        int idx = 0;
        for(int i = 0; i < count0; i++) {
            nums[idx++] = 0;
        }
        for(int i = 0; i < count1; i++) {
            nums[idx++] = 1;
        }
        for(int i = 0; i < count2; i++) {
            nums[idx++] = 2;
        }

    }

    public static void main(String[] args) {
        sortColors sc = new sortColors();

        int[] nums = {2,0,2,1,1,0};
        sc.sortColors(nums);
        System.out.println("Sorted colors: " + Arrays.toString(nums));
    }
}