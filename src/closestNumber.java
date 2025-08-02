//Given two integers n and m (m != 0). Find the number closest to n and
// divisible by m. If there is more than one such number, then output the one having
// maximum absolute value.


class closestNumber {

    static int closest(int n, int m)  {
        int q = n / m;

        // 1st possible closest number
        int n1 = m * q;

        // 2nd possible closest number
        int n2 = (n * m) > 0 ? (m * (q + 1)) : (m * (q - 1));

        // if true, then n1 is the required closest number
        if (Math.abs(n - n1) < Math.abs(n - n2))
            return n1;

        // else n2 is the required closest number
        return n2;
    }

    public static void main(String args[]) {
        int n = 13, m = 4;
        System.out.println(closest(n, m));

    }
}
