import java.util.*;

public class CountInversion {
    public long InvCount(List<Integer> arr) {
        int n = arr.size();
        int[] nums = new int[n];
        int[] temp = new int[n];

        for(int i = 0; i < n; i++) {
            nums[i] = arr.get(i);
        }

        return mergeSort(nums, temp, 0, n - 1);
    }

    private static long mergeSort(int[] arr, int[] temp, int left, int right) {
        long count = 0;

        if(left < right) {
            int mid = (left + right) / 2;

            count = count + mergeSort(arr, temp, left, mid);
            count = count + mergeSort(arr, temp, mid + 1, right);
            count = count + merge(arr, temp, left, mid, right);
        }

        return count;
    }

    private static long merge(int[] arr, int[] temp, int left, int mid, int right) {
        int i = left, j = mid + 1, k = left;
        long count = 0;

        while(i <= mid && j <= right) {
            if(arr[i] <= arr[j]) {
                temp[k] = arr[i];
                k++; i++;
            } else {
                temp[k] = arr[j];
                k++; j++;
                count += (mid - i + 1);
            }
        }

        while(i <= mid) temp[k++] = arr[i++];
        while(j <= right) temp[k++] = arr[j++];

        for(int i1 = left; i1 <= right; i1++) {
            arr[i1] = temp[i1];
        }

        return count;
    }

    public static void main(String[] args) {
        CountInversion ci = new CountInversion();
        List<Integer> arr = Arrays.asList(6, 3, 5, 2, 7);
        System.out.println(ci.InvCount(arr));
    }
}
