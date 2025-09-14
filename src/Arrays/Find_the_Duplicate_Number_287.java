package Arrays;

public class Find_the_Duplicate_Number_287 {
    class Solution {
        public int findDuplicate(int[] nums) {
            int hare = nums[0];
            int tr = nums[0];

            while(true){
                hare = nums[nums[hare]];
                tr = nums[tr];
                if(hare==tr) break;
            }
            hare = nums[0];
            while(hare!=tr){
                hare = nums[hare];
                tr = nums[tr];
            }
            return tr;
        }
    }
}
