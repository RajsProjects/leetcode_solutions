class Solution {
    public int longestWPI(int[] hours) {

        int n = hours.length;
        int[] prefix = new int[n + 1];

        // Build prefix sum
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + (hours[i] > 8 ? 1 : -1);
        }

        // Build monotonic stack
        int[] stack = new int[n + 1];
        int top = -1;

        for (int i = 0; i <= n; i++) {
            if (top == -1 || prefix[i] < prefix[stack[top]]) {
                stack[++top] = i;
            }
        }

        // Find longest interval
        int maxLength = 0;

        for (int i = n; i >= 0; i--) {
            while (top >= 0 && prefix[i] > prefix[stack[top]]) {
                maxLength = Math.max(maxLength, i - stack[top]);
                top--;
            }
        }

        return maxLength;
    }
}