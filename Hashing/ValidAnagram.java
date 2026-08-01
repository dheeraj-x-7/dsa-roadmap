/* Question -> Given two strings s and t, return true if t is an anagram of s, and false otherwise.

 Approach - sotre the character in map and increase the frequency when the character from string s 
            decrese the frequency when character from string t
            if strings are anagram then the frequency of all character should be zero
 

*/
package Hashing;

import java.util.HashMap;
class Solution {
  
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i =0;i<s.length();i++){
            char c1 = s.charAt(i);
            char c2 = t.charAt(i);
            map.put(c1,map.getOrDefault(c1,0)+1);
            map.put(c2,map.getOrDefault(c2,0)-1);
        }
        for(int value: map.values()){
            if(value != 0) return false;
        }
        return true;
    }
}