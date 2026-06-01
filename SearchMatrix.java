public class SearchMatrix {
    public boolean searchMat(int[][] matrix, int target) {
            int m = matrix.length, n = matrix[0].length;
            int left = 0, right = m * n - 1;

            while(left <= right) {
                int mid = left + (right - left) / 2;

                int row = mid / n, col = mid % n;

                int value = matrix[row][col];
                if(value == target) {
                    return true; 
                } else if(value < target) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            } return false;

    }

    public static void main(String[] args) {
        int[][] matrix = {
            {1,3,5,7},
            {10,11,16,20},
            {23,30,34,60}
        };

        SearchMatrix sm = new SearchMatrix();
        System.out.println(sm.searchMat(matrix, 3));
    }
} 