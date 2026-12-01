
class Solution {

    long gcd(long a, long b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }

    long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }

    long count(long x, long a, long b, long c) {

        long lcmAB = lcm(a, b);
        long lcmBC = lcm(b, c);
        long lcmAC = lcm(a, c);

        long lcmABC = lcm(lcmAB, c);

        return (x / a) + (x / b) + (x / c)
                - (x / lcmAB)
                - (x / lcmBC)
                - (x / lcmAC)
                + (x / lcmABC);
    }

    public int nthUglyNumber(int n, int a, int b, int c) {

        long low = 1;
        long high = 2_000_000_000L;

        while (low < high) {

            long mid = low + (high - low) / 2;

            if (count(mid, a, b, c) >= n) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return (int) low;
    }
}
