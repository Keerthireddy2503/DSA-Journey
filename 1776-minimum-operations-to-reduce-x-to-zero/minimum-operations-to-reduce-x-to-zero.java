class Solution {
    public int minOperations(int[] nums, int x) {
        int sum =0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
        }
        int key = sum-x;
        int maxlen = -1;
        int total =0 ;
        int left =0;
        for(int right=0;right<nums.length;right++){
            total+=nums[right];
            while (total > key && left <= right) {
                total -= nums[left];
                left++;
            }

            if (total == key) {
                maxlen = Math.max(maxlen, right - left + 1);
            }
        }

        return maxlen == -1 ? -1 : nums.length - maxlen;

     }
}