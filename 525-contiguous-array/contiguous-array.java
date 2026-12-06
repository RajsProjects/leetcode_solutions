class Solution {
    public int findMaxLength(int[] nums) {
        int n = nums.length;

        for(int i = 0; i < n; i++){
            if(nums[i] == 0){
                nums[i] = -1;
            }
        }

        int prefix = 0;

        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);
        
        int maxLen = 0;
        
        for(int i = 0; i < n; i++){
            prefix += nums[i];

            if(!map.containsKey(prefix)){
                map.put(prefix, i);
            }
            int left = map.get(prefix);
            maxLen = Math.max(maxLen, i - left);
        }

        return maxLen;
    }
}