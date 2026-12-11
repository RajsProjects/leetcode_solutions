class Solution {
    static final int MOD = 1_000_000_007;
    static final int MAX = 200;

    public int subsequencePairCount(int[] nums) {

        int[][] dp = new int[MAX + 1][MAX + 1];

        dp[0][0] = 1;

        for (int num : nums) {

            int[][] next = new int[MAX + 1][MAX + 1];

            for (int a = 0; a <= MAX; a++) {
                for (int b = 0; b <= MAX; b++) {

                    if (dp[a][b] == 0) {
                        continue;
                    }

                    // Choice 1: Skip
                    next[a][b] = (next[a][b] + dp[a][b]) % MOD;

                    // Choice 2: Add to A
                    int newA = gcd(a, num);

                    next[newA][b] =
                        (next[newA][b] + dp[a][b]) % MOD;

                    // Choice 3: Add to B
                    int newB = gcd(b, num);

                    next[a][newB] =
                        (next[a][newB] + dp[a][b]) % MOD;
                }
            }

            dp = next;
        }

        int answer = 0;

        for (int g = 1; g <= MAX; g++) {
            answer = (answer + dp[g][g]) % MOD;
        }

        return answer;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }
}