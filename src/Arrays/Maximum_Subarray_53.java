package Arrays;

public class Maximum_Subarray_53 {
    class Solution {
        public int maxSubArray(int[] nums) {
            int total = 0;
            int res = nums[0];
            for(int i : nums){
                total += i;
                res = Math.max(res,total);
                if(total<0) total=0;
            }
            return res;
        }
    }
}

/*
    approach to solve
        first we initialise two variables as total(curr sum) and res
        now we iterate through the array and add elements one by one to the total
        and check every time if total>res update the res = total
        if any moment our total gets negative reset it to zero, so it can produce larger sum
 */
