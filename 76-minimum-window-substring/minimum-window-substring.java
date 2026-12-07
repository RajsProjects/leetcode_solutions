class Solution {
    public String minWindow(String s, String t) {
        int m = s.length();
        int n = t.length();

        if(n > m){
            return "";
        }

        int[] required = new int[128];
        int[] window = new int[128];

        int requiredCount = 0;

        for(char c : t.toCharArray()){
            if(required[c] == 0){
                requiredCount++;
            }

            required[c]++;
        }

        int left = 0;
        int minLen = Integer.MAX_VALUE;
        int start = 0;
        int formed = 0;

        for(int right = 0; right < m; right++){
            char c = s.charAt(right);
            window[c]++;

            if (required[c] > 0 &&
                window[c] == required[c]) {
                formed++;
            }

            while (formed == requiredCount) {

                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    start = left;
                }

                char leftChar = s.charAt(left);
                window[leftChar]--;

                if (required[leftChar] > 0 &&
                    window[leftChar] < required[leftChar]) {
                    formed--;
                }

                left++;
            }
        }
        return minLen == Integer.MAX_VALUE
            ? ""
            : s.substring(start, start + minLen);
    }
}