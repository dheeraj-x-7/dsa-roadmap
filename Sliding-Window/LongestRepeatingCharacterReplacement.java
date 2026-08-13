/*
    Question -> 
    You are given a string s and an integer k. You can choose any character of the string and change it to any other uppercase English character. You can perform this operation at most k times.

Return the length of the longest substring containing the same letter you can get after performing the above operations.

 Solution -> use sliding window with HashMap and 2 pointer technique
            i used a increasing sliding window approach if the non max freqent character are less than or equal to k , then moved forward right pointer if it is not then i move left and right
             both pointers cause in question we want max length of substring so here shrinking the window size not making any sense,
        Time Complexity - O(n)
        Space Complexity - O(1
*/
import java.util.HashMap;
class Solution {
    public int characterReplacement(String s, int k) {
        if(s.length() <= k) return s.length();
        if (s.length() == 1) return 1;
       int max_len =0;
       int left =0;
       int right = 0;
       int max_freq = 0;
       HashMap<Character,Integer> map = new HashMap<>();
       while(right<s.length()){
        map.put(s.charAt(right),map.getOrDefault(s.charAt(right),0)+1);
        max_freq = Math.max(max_freq,map.get(s.charAt(right)));
        if(right - left - max_freq +1 <=k){
            
            right++;
            max_len = Math.max(max_len,right-left);
        }
        else{
            map.put(s.charAt(left),map.get(s.charAt(left))-1);
            left++;
            right++;
        }
       }
    return max_len;
        
    }
}