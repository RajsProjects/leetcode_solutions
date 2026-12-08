import java.util.*;

class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {

        HashMap<Long, Integer> map = new HashMap<>();
        map.put(0L, -1);

        long prefix = 0;

        for (int i = 0; i < nums.length; i++) {

            prefix += nums[i];

            long remainder;

            if (k == 0) {
                remainder = prefix;
            } else {
                remainder = Math.floorMod(prefix, Math.abs((long) k));
            }

            if (map.containsKey(remainder)) {
                if (i - map.get(remainder) >= 2) {
                    return true;
                }
            } else {
                map.put(remainder, i);
            }
        }

        return false;
    }
}