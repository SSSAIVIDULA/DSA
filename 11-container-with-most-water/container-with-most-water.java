class Solution {
    public int maxArea(int[] height) {
        int left=0;
        int right=height.length-1;
        int capacity=0;
        int maximum=0;
        while(left<right){
            capacity=(right-left)*Math.min(height[left],height[right]);
            maximum=Math.max(capacity,maximum);
            if(height[left]<height[right]){
                left++;
            }
            else{
                right--;
            }
        }
        return maximum;
    }
}