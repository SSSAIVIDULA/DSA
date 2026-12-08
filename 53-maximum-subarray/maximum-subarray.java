class Solution {
    public int maxSubArray(int[] nums) {
        int maximum=Integer.MIN_VALUE;
        int sum=0;
        for(int i=0;i<nums.length;i++){
             sum=sum+nums[i];
            if(nums[i]>sum){
                sum=nums[i];
            }
            else{
                sum=sum;
            }
            maximum=Math.max(maximum,sum);
        }
        return maximum;
    }
}