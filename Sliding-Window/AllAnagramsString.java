/* Question -> Given two strings s and p, return an array of all the start indices of p's anagrams in s. 
    You may return the answer in any order 
    
    Solution -> use Fixed Sliding Window Algorithm. and Use fixed integer Arrays of Size 26 to Track and compare character frequencies.

    Time Complexity -> O(N)
    Space Complexity -> )(1)
    */
    import java.util.ArrayList;
    import java.util.List;
    import java.util.Arrays;
    
    class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> list = new ArrayList<Integer>();
        if(p.length()>s.length()) return list;
        int[] pCount = new int[26];
        int[] sCount = new int[26];
        for( int i =0; i<p.length();i++){
            pCount[p.charAt(i)-'a']++;
            sCount[s.charAt(i)-'a']++;
        }
        if(Arrays.equals(pCount,sCount)) list.add(0);
        
        for(int i = p.length();i<s.length();i++){
            sCount[s.charAt(i)-'a']++;
            sCount[s.charAt(i-p.length())-'a']--;

            if(Arrays.equals(sCount,pCount)) list.add(i-p.length()+1);
        }
        return list;
    }
}