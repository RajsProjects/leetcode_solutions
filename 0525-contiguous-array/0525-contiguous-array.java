class Solution {
    public int findMaxLength(int[] nums) {
        int n = nums.length;
        int prefix = 0;

        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);

        int maxLen = 0;
        
        for(int i = 0; i < n; i++){
            prefix += (nums[i] == 0) ? -1 : 1;

            if(!map.containsKey(prefix)){
                map.put(prefix, i);
            }
            int left = map.get(prefix);
            maxLen = Math.max(maxLen, i - left);
        }

        return maxLen;
    }
}