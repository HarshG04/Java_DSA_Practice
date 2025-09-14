package Arrays;

public class Majority_Element_169 {
    class Solution {

        // // TC = O(n) SC = O(n)
        // public int majorityElement(int[] nums) {
        //     HashMap<Integer,Integer> map = new HashMap<>();
        //     double ansFreq = Math.floor(nums.length/2);
        //     System.out.println(ansFreq);
        //     for(int i : nums){
        //         map.put(i,map.getOrDefault(i,0)+1);
        //         if(map.get(i)>ansFreq) return i;
        //     }
        //     return -1;
        // }


        // TC = O(n) SC = O(1)
        // Moore's Voting Algorithm

        public int majorityElement(int[] nums){
            int ans = 0;
            int freq = 0;
            for(int i : nums){
                if(freq==0) ans = i;
                freq += ans==i ? 1 : -1;
            }
            return ans;
        }
    }
}
