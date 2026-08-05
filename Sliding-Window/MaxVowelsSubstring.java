/* Question -> Given a string s and an integer k, return the maximum number of vowel letters in any substring of s with length k.

    Vowel letters in English are 'a', 'e', 'i', 'o', and 'u'.

    Solution -> use fixed Sliding Window Algorithm and HashSet.
    Time Complexity -> O(n)
    Space Complexity -> O(1)
 */
    import java.util.HashSet;

    class Solution {
    public int maxVowels(String s, int k) {
        HashSet<Character> vowels = new HashSet<>();
        vowels.add('a');
        vowels.add('e');
        vowels.add('i');
        vowels.add('o');
        vowels.add('u');
        
        int count =0;
        
        for(int i=0;i<k;i++){
            
            if(vowels.contains(s.charAt(i))) count++;
        }
        int max_count = count;
        for(int i=k; i<s.length();i++){
            if(vowels.contains(s.charAt(i-k))) count--;
            if(vowels.contains(s.charAt(i))) count++;
            max_count = Math.max(count,max_count);
        }
        return max_count;
    }
}