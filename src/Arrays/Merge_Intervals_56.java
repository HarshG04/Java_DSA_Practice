package Arrays;


import java.util.*;

public class Merge_Intervals_56 {
    class Solution {


    /*
        TC : O(n2)
        SC : O(n)
    */
        // public int[][] merge(int[][] intervals) {
        //     sort(intervals);

        //     List<int[]> ans = new ArrayList<>();

        //     int[] prev = intervals[0];
        //     for(int i=1;i<intervals.length;i++){
        //         if(prev[1]>=intervals[i][0]){
        //             prev[1] = Math.max(prev[1],intervals[i][1]);
        //         }else{
        //             ans.add(prev);
        //             prev = intervals[i];
        //         }
        //     }
        //     ans.add(prev);

        //     return ans.toArray(new int[ans.size()][]);

        // }
        // public void sort(int[][] arr){
        //     for(int i=0;i<arr.length;i++){
        //         for(int j=i+1;j<arr.length;j++){
        //             if(arr[i][0]>arr[j][0]) swap(arr,i,j);
        //         }
        //     }
        // }
        // public void swap(int[][] arr,int i,int j){
        //     int a = arr[i][0];
        //     int b = arr[i][1];

        //     arr[i][0] = arr[j][0];
        //     arr[i][1] = arr[j][1];
        //     arr[j][0] = a;
        //     arr[j][1] = b;

        // }

        /*
           TC : O(nlog(n))
           SC : O(n)
       */
        public int[][] merge(int[][] intervals) {

            // nlog(n)
            Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

            List<int[]> ans = new ArrayList<>();

            int[] prev = intervals[0];
            // n
            for (int i = 1; i < intervals.length; i++) {
                if (prev[1] >= intervals[i][0]) {
                    prev[1] = Math.max(prev[1], intervals[i][1]);
                } else {
                    ans.add(prev);
                    prev = intervals[i];
                }
            }
            ans.add(prev);

            return ans.toArray(new int[ans.size()][]);
        }
    }


}


/*
    Approach to solve
        Sort the intervals array based on the 0th index
        Comapare and merge them

*/
