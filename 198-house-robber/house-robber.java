class Solution {
    public int rob(int[] nums) {
        
        int prev1 = 0;
        int prev2 = 0;

        for(int num : nums){
            int current = Math.max(num + prev2, prev1);

            prev2 = prev1;
            prev1 = current;
        }
        return prev1;
    }
}

