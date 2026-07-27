/* Question - Given an integer array nums, move all 0's to the end of it while maintaining
                 the relative order of the non-zero elements.
 */

class Solution {
    public void moveZeroes(int[] nums) {
        if(nums.length<2) return;
       int i = 0;
       int j = 1 ;
       while(i< nums.length && j< nums.length){
        if(nums[i]==0 && nums[j]!=0){
           int  temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
            i++;
            j++;
        }
        else if(nums[i]!=0){
            if(j==i+1){
                j++;
            }
            i++;

        }
        else{

            j++;
        }
       }
    }
}
