class Solution {
    public double myPow(double x, int n) {
        if (x == 1.0) {
            return x;
        } else if (x == -1.0) {
            return (n & 1) != 0 ? x : -x;
        } else if (n >= 0) {
            return myPowRecursive(x, n, 1.0);
        } else {
            return myPowRecursive(1 / x, -n, 1.0);
        }
    }

    private double myPowRecursive(double x, int n, double res) {
        if (n == 0 || res == 0.0) {
            return res;
        }
        return myPowRecursive(x, n - 1, res * x);
    }
}
