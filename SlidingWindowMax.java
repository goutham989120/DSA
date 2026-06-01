public class SlidingWindowMax {
    public int[] maxSlidingWin(int[] nums, int k) {
        int n = nums.length;

        if(n == 0) return new int[0];

        int[] result = new int[n - k + 1];

        int[] dq = new int[n];
        int front = 0, rear = -1;

        int resIndex = 0;

        for(int i = 0; i < n; i++) {
            if(front <= rear && dq[front] < i - k + 1) {
                front++;
            }

            while(front <= rear && nums[dq[rear]] < nums[i]) {
                rear--;
            }

            rear++;
            dq[rear] = i;
            

            if(i >= k - 1) {
                result[resIndex++] = nums[dq[front]];
            }
        }

        return result;
    }

    public static void main(String[] args) {
        SlidingWindowMax winMax = new SlidingWindowMax();
        int[] nums = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;
        
        int[] res = winMax.maxSlidingWin(nums, k);
        for(int i = 0; i < res.length; i++) {
            int num = res[i];
            System.out.println(num + " ");
        }
    }
}
