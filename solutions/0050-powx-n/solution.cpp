class Solution {
public:
    double myPow(double x, int n) {
        if (x == 0.0 || x == 1.0) {
            return x;
        } else if (x == -1.0) {
            return n & 1 ? x : -x;
        } else if (n >= 0) {
            return powRecursive(1.0, x, n);
        } else {
            return powRecursive(1.0, 1 / x, -((long long)n));
        }
    }

    double powRecursive(double res, double x, long long n) {
        if (n == 0 || res == 0.0) {
            return res;
        }
        return powRecursive(res * x, x, n - 1);
    }
};
