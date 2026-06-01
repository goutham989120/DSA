class Pow_n {   
    public double myPow(double x, int n) {
        long N = n;  // FIX
        
        if (N == 0) return 1.0;

        if (N < 0) {
            x = 1 / x;
            N = -N;
        }

        double result = 1;

        while (N > 0) {
            if (N % 2 == 1) {
                result = result * x;
            }

            x = x * x;
            N = N / 2;
        }
        return result;
    }

    public static void main(String[] args) {
        Pow_n sol = new Pow_n();
        double x = 2.0;
        int n =-10;// edge case
        System.out.println(sol.myPow(x, n));
    }
}