class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        Map<Character,Integer> map=new HashMap<>();
        for(int i=0;i<ransomNote.length();i++){
            map.put(ransomNote.charAt(i),map.getOrDefault(ransomNote.charAt(i),0)+1);
        }
        for(int i=0;i<magazine.length();i++){
            if(map.containsKey(magazine.charAt(i))){
                char ch=magazine.charAt(i);
               map.put(ch,map.getOrDefault(ch,0)-1);
               if(map.get(ch)==0){
                map.remove(ch);
               }
            }
            
        }
        if(map.isEmpty()) return true;
        else return false;
    }
}