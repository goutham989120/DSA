public class Repeat_Missing_Num {

    // Your solution method
    public static int[] findMissingAndRepeatedValues(int[][] grid) {
    // int n = 3;
    int n = grid.length;
    int xor = 0;

    // Step 1: XOR all grid elements
    for (int i = 0; i < grid.length; i++) {
        for (int j = 0; j < grid[i].length; j++) {
            xor ^= grid[i][j];
           System.out.println("XOR after processing " + grid[i][j] + ": " + xor);
        }
    }

    // Step 2: XOR with 1 to n^2
    for (int i = 1; i <= n * n; i++) {
        xor ^= i;
        System.out.println("XOR after processing " + xor);
    }

    // Step 3: Get rightmost set bit
    int mask = xor & (-xor);
    System.out.println("Mask (rightmost set bit): " + mask);

    int a = 0, b = 0;

    // Step 4: Divide grid elements
    for (int i = 0; i < n; i++) {
        for (int j = 0; j < n; j++) {
            if ((grid[i][j] & mask) == 0) 
                a ^= grid[i][j];          
            else
                b ^= grid[i][j];
            System.out.println("a: " + a + ", b: " + b);
        }
    }

    // Step 5: Divide 1 to n^2
    for (int i = 1; i <= n * n; i++) {
        if ((i & mask) == 0)
            a ^= i;
        else
            b ^= i;
        System.out.println("a: " + a + ", b: " + b);
    }

    // Step 6: Check which is repeating
    int repeating = -1, missing = -1;

    boolean found = false;
    for (int[] row : grid) {
        for (int num : row) {
            if (num == a) {
                repeating = a;
                missing = b;
                found = true;
                break;
            }
        }
        if (found) break;
    }

    if (!found) {
        repeating = b;
        missing = a;
    }

    return new int[]{repeating, missing};
}

    // Entry point
    public static void main(String[] args) {

        int[][] grid = {
            {9, 1, 7},
            {8, 9, 2},
            {3, 4, 6}
        };

        int[] result = findMissingAndRepeatedValues(grid);

        System.out.println("Repeated: " + result[0]);
        System.out.println("Missing: " + result[1]);
    }
}