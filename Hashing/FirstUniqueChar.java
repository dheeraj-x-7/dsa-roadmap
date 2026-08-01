/* Question -> Given a string s, find the first non-repeating character in it and return its index. If it does not exist, return -1.

 solution -> store all characters in hashmap and its freq (zero means the element's frequency is 1)
            then search for character in string and return first character index which frequency is one (0)

*/
package Hashing;
import java.util.HashMap;
class Solution {
    public int firstUniqChar(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            map.put(c,map.getOrDefault(c,-1)+1);
        }
        
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            int val = map.get(c);
            if(val==0) return i;
        }
        return -1;
    }
}