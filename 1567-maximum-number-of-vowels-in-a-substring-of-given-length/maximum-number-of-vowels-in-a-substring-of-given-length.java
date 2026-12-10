class Solution {
    public int maxVowels(String s, int k) {
        int count=0;
        char[] arr=s.toCharArray();
        for(int i=0;i<k;i++){
            if(arr[i]=='a' || arr[i]=='e' || arr[i]=='i' || arr[i]=='o' || arr[i]=='u'){
                count++;
            }
        }
        int maximum=count;
        for(int i=0;i<arr.length-k;i++){
         if(arr[i]=='a' || arr[i]=='e' || arr[i]=='i' || arr[i]=='o' || arr[i]=='u'){
            count--;
         }   
         if(arr[i+k]=='a' || arr[i+k]=='e' || arr[i+k]=='i' || arr[i+k]=='o' || arr[i+k]=='u'){
            count++;
         }
         maximum=Math.max(maximum,count);
        }
        return maximum;
    }
}