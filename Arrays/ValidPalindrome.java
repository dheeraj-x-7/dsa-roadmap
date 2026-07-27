/*question - 
                A phrase is a palindrome if, after converting all uppercase letters into 
                lowercase letters and removing all non-alphanumeric characters, 
                it reads the same forward and backward. Alphanumeric characters 
                include letters and numbers.
                Given a string s, return true if it is a palindrome, or false otherwise.
 */
class Solution {
    public boolean isPalindrome(String s) {
        String str = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        int i = 0;
        int j = str.length() - 1;
        while (i < j) {
            if (str.charAt(i) != str.charAt(j)) {
                return false;
            } else {
                i++;
                j--;
            }
        }
        return true;
    }
}