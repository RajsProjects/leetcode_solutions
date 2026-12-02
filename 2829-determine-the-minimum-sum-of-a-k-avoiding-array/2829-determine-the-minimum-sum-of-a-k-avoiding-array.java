class Solution {
    public int minimumSum(int n, int k) {
        int sum = 0;
        int count = 0;

        HashSet<Integer> selected = new HashSet<>();

        for(int num = 1; count < n; num++){
            if(!selected.contains(k - num)){
                selected.add(num);
                sum += num;
                count++;
            }
        }

        return sum;
    }
}