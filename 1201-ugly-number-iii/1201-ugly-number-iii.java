
class Solution {
    static long gcd(long a, long b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }

    static long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }

    public long countUglyNumbers(long mid, long a, long b, long c) {
        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);
        long abc = lcm(ab, c);

        long count = mid / a + mid / b + mid / c
                - mid / ab
                - mid / bc
                - mid / ac
                + mid / abc;

        return count;
    }

    public int nthUglyNumber(int n, int a, int b, int c) {
        long l = 1;
        long r = 2_000_000_000L;
        long result = 0;

        while (l <= r) {
            long mid = l + (r - l) / 2;

            if (countUglyNumbers(mid, a, b, c) >= n) {
                result = mid;
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }

        return (int) result;
    }
}
