/*
    Question -> 
   Given a string s, return the maximum length of a substring such that it contains at most two occurrences of each character.
 

 Solution -> use sliding window with 2 pointer technique
            i used a increasing sliding window approach and create a array of 26 elements which store the frequency of characters.
            if all character's frequency in substring is lower than 3 i increase the size of window by moving forward to right poinrer
            if any character frequency greater than 2 just move the window forward
        Space Complexity - O(1)
        Time Complexity - o(n * k) = o(N)

*/
class Solution {
    public int maximumLengthSubstring(String s) {
        int[] arr = new int[26];
        int left = 0;
        int right = 0;
        int max_len = 0;
        while(right<s.length()){
           arr[s.charAt(right)-'a']++;
            if(max_freq(arr) <= 2 ){
                right++;
                max_len = Math.max(max_len, right-left);
            }
            else{
                arr[s.charAt(left++) - 'a']--;
                right++;
            }

        }
        return max_len;
    }
    private int max_freq(int[] arr){
        int max = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i]>max) max = arr[i];
        }
        return max;
    }
}