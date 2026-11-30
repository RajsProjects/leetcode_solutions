class NumArray {

    private final int[] prefix;

    public NumArray(int[] nums) {
        int size = nums.length;

        prefix = new int[size + 1];
        prefix[0] = 0; 
        int sum = 0;

        for(int i = 0; i < size; i ++){
            prefix[i + 1] = sum += nums[i];
        }
    }
    
    public int sumRange(int left, int right) {
        int sum = prefix[right + 1] - prefix[left];
        return sum;
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * int param_1 = obj.sumRange(left,right);
 */