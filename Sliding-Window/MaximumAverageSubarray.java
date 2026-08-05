/*
   problem ->  You are given an integer array nums consisting of n elements, and an integer k.

    Find a contiguous subarray whose length is equal to k that has the maximum average value and 
    return this value. Any answer with a calculation error less than 10-5 will be accepted.

    Solution -> use fixed sliding window algorithm and store maximum average value
    Time Complexity - O(n)
    Space Complexity - O(1)
*/
import java.math.*;

class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double avg = -Double.MAX_VALUE;
        double sum = 0;
        int left = 0;
        int right = 0;
        while(right<nums.length){
            sum += nums[right];
            if(right - left < k-1){
                right ++;
            }
            else{
                avg = Math.max(avg,sum/k);
                sum -= nums[left];
                left++;
                right++;
                if(right>nums.length){
                    sum +=nums[right];
                }
            }
        }
        return avg;
    }
}