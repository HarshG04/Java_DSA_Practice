package Arrays;

public class Sort_Colors_75 {
    class Solution {
        public void sortColors(int[] nums) {
            int r = 0, w = 0, b = nums.length-1;
            while(w<=b){
                if(nums[w]==2){
                    swap(nums,w,b);
                    b--;
                }else if(nums[w]==0){
                    swap(nums,w,r);
                    r++;
                    w++;
                }else{
                    w++;
                }
            }
        }
        public void swap(int[] nums,int i,int j){
            int temp = nums[j];
            nums[j] = nums[i];
            nums[i] = temp;

        }
    }
}
