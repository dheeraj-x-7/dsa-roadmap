/* Question -> Given two positive integers a and b, find GCD of a and b.
    
    Solution -> use Euclidean Algorithm - recursive approach
    Time Complexity -> O(logN)
    Space Complexity -> )(1)
*/

class Solution {
    public static int gcd(int a, int b) {
        // code here
        return gcdCal(a,b);
    }
    private static int gcdCal(int a, int b){
        if(Math.min(a,b) == 0) return Math.max(a,b);
        return gcdCal(Math.max(a,b) % Math.min(a,b), Math.min(a,b));
        
    }
}
