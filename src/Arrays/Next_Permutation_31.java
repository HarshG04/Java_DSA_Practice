package Arrays;

public class Next_Permutation_31 {
    class Solution {
        public void nextPermutation(int[] nums) {
            int firstDec = -1;
            int i = nums.length-1;
            // first decresing element from the right
            while(i>0){
                if(nums[i-1]<nums[i]){
                    firstDec = nums[i-1];
                    break;
                }
                i--;
            }

            // if(i==0)
            if(i==0){
                reverse(nums,i,nums.length-1);
                return;
            }

            // smallest element from right greater than firstDec
            int j=nums.length-1;
            int idx = -1;
            while(j>=i){
                if(nums[j]>firstDec){
                    idx=j;
                }
                j--;
            }
            //swap both numbers
            int temp = nums[i-1];
            nums[i-1] = nums[idx];
            nums[idx] = temp;

            j = nums.length-1;
            reverse(nums,i,nums.length-1);


        }
        public void reverse(int[] nums,int i,int j){

            while(i<j){
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                i++;
                j--;
            }
        }
    }



    /*
        Approach to solve
        We need to find the first decreasing element from the right of the list.
        Then, we need to find the smallest element from the right side that is greater than the first decreasing element.
        We swap these two elements
        Finally we reverse the sublist from the first decreasing element(i || i+1) to the end of the list.
     */
}
