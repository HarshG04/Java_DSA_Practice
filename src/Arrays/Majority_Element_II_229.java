package Arrays;

import java.util.ArrayList;
import java.util.List;

public class Majority_Element_II_229 {
    class Solution {
        // // // TC = O(n) SC = O(n)
        // public List<Integer> majorityElement(int[] nums) {
        //     HashMap<Integer,Integer> map = new HashMap<>();
        //     List<Integer> res = new ArrayList<>();

        //     double ansFreq = Math.floor(nums.length/3);
        //     for(int i : nums){
        //         map.put(i,map.getOrDefault(i,0)+1);
        //     }
        //     for(int key : map.keySet()){
        //         if(map.get(key)>ansFreq) res.add(key);
        //     }
        //     return res;
        // }


        // Boyer-Moore Majority Vote Algorithm
        public List<Integer> majorityElement(int[] nums) {
            int maj1=0,count1=0,maj2=0,count2=0;
            for(int val:nums){
                if(val==maj1) count1++;
                else if(val==maj2) count2++;
                else if(count1==0){
                    maj1=val;
                    count1++;
                }else if(count2==0){
                    maj2=val;
                    count2++;
                }else{
                    count1--;
                    count2--;
                }
            }
            count1=0;count2=0;
            for(int val:nums){
                if(val==maj1) count1++;
                else if(val==maj2) count2++;
            }

            ArrayList<Integer> res = new ArrayList<>();
            if(count1>(nums.length/3)) res.add(maj1);
            if(count2>(nums.length/3)) res.add(maj2);

            return res;

        }

    }
}
