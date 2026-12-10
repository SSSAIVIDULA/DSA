class Solution {
    public int longestSubarray(int[] nums) {
        int left=0;
        int right=0;
        int count=0;
        int maximum=0;
        int one=0;
        while( right<nums.length){
            if(nums[right]==1){
                count++;
            }
            if(nums[right]==0){
                one++;
            }
            while(one>1){
                if(nums[left]==0){
                    one--;
                }
                if(nums[left]==1){
                    count--;
                }
                left++;
            }
         maximum=Math.max(maximum,count);
         right++;
        }
        if(one==0){
            return maximum-1;
        }
        return maximum;
    }
}