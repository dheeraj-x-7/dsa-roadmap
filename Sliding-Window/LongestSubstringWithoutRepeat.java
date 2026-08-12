/*
Question -> Given a string s, find the length of the longest substring without duplicate characters.

 Solution -> use sliding window with HashMap and 2 pointer technique
        Time Complexity - O(n)
        Space Complexity - O(1)
*/
import java.math.MathContext;
import java.util.HashMap;
class Solution {
    public int lengthOfLongestSubstring(String s) {
        int max_len = 0;
        HashMap<Character,Integer> map = new HashMap<>();
        int left = 0;
        int right = 0;
        while(right<s.length()){
            if(map.containsKey(s.charAt(right))){
                if(map.get(s.charAt(right))>=left){
                    left = map.get(s.charAt(right))+1;
                }
            }
            map.put(s.charAt(right),right);
            right++;
            max_len = Math.max(max_len,right-left);
           }
        return max_len;
    }
}