package Arrays;

import java.util.*;

public class Reverse_Pairs_493 {
    class Solution {

        // TC = O(n2) TLE
        // public int reversePairs(int[] nums) {
        //     int count = 0;
        //     for(int i=0;i<nums.length;i++){
        //         for(int j=i+1;j<nums.length;j++){
        //             if(nums[i]>2*nums[j]) count++;
        //         }
        //     }
        //     return count;
        // }


        // TC => O(n.nlog(n)) = O(n2log(n))
        // public int reversePairs(int[] nums) {
        //     int count = 0;
        //     for(int i=0;i<nums.length-1;i++){
        //         count += binarySearch(nums,i+1,nums[i]);
        //     }
        //     return count;
        // }
//         public int binarySearch(int[] nums,int s,int t){
//            int[] temp = nums.clone();
//             Arrays.sort(temp,s,temp.length);
//             int si = s;
//             int ei = temp.length-1;
//             int count = 0;
//             while(si<=ei){
//                 int mid = (si+ei)/2;
//                 if(temp[mid]*2>=t) ei = mid-1;
//                 else{
//                     count++;
//                     si = mid+1;
//                 }
//             }
//
//             return count;
//         }


        public int reversePairs(int[] nums) {
            return MergeSort(nums, 0, nums.length - 1);
        }

        public int MergeSort(int[] nums, int i, int j) {
            if (i >= j) return 0;
            int mid = (i + j) / 2;
            int count = MergeSort(nums, i, mid);
            count += MergeSort(nums, mid + 1, j);
            count += countPair(nums, i, mid, j);
            merge(nums, i, mid, j);
            return count;
        }

        public int countPair(int[] nums, int i, int mid, int j) {
            int count = 0;
            int r = mid + 1;
            for (int k = i; k <= mid; k++) {
                while (r <= j && (long) nums[k] > 2L * nums[r]) r++;
                count += (r - (mid + 1));
            }
            return count;
        }

        public void merge(int[] nums, int i, int mid, int j) {
            ArrayList<Integer> temp = new ArrayList<>();
            int l = i, r = mid + 1;
            while (l <= mid && r <= j) {
                if (nums[l] <= nums[r]) temp.add(nums[l++]);
                else temp.add(nums[r++]);
            }
            while (l <= mid) temp.add(nums[l++]);
            while (r <= j) temp.add(nums[r++]);

            for (int k = i; k <= j; k++) {
                nums[k] = temp.get(k - i);
            }
        }

    }
}