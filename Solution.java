class Solution {
    public double myPow(double x, int n) {
        if (n == 0) return 1.0;
        if(n < 0) {
            x = 1/x;
            n = -n;
        }
        double result = 1;

        while(n > 0) {
            if(n % 2 == 1) {
                result = result * x;
            }

            x = x * x;
            n = n / 2;
        }
        return result;
    }
    public static void main(String[] args) {
        Solution sol = new SOlution();
        double x = 2.0;
        int n = 10;
        System.out.println(sol.myPow(x, n));
    }
}
