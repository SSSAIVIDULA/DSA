class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }
        int count;
        int maximum=0;
        for(int num:set){
        
            count=1;
            if(!set.contains(num-1)){
                while(set.contains(num+1)){
                    count++;
                    num++;
                }
            }
       
        maximum=Math.max(count,maximum);
        }
        return maximum;
    }
}