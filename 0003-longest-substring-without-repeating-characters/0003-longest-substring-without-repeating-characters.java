class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] arr = new int[128];
        int left = 0;
        int max = 0;
        for(int right = 0;right<s.length();right++){
            char ch = s.charAt(right);
            if(arr[ch]>left){
                left = arr[ch];
            }
         arr[ch] = right +1;
        
        max = Math.max(max,right - left+1);
    }
    return max;


      
         
                
            
        
    
    }
}