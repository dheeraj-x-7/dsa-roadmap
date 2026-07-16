//  problem - Remove Duplicates from Sorted Array
// solution - iterate the array if current number is not equal or grater than the previous number then store it in original array

class Solution {
    public int removeDuplicates(int[] nums) {
        int k = 1;
        for(int i=1;i<nums.length;i++){
            if(nums[i]>nums[i-1]) {
                nums[k++] = nums[i];
            }
        }
        return k;
    }
}