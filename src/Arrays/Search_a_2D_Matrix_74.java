package Arrays;

public class Search_a_2D_Matrix_74 {
    class Solution {

        // // O(m + log(n)) > O(log(m*n))
        // public boolean searchMatrix(int[][] matrix, int target) {
        //     for(int[] arr:matrix){
        //         if(target<=arr[arr.length-1]){
        //             return binarySearch(arr,target);
        //         }
        //     }
        //     return false;
        // }
        // public boolean binarySearch(int[] arr,int t){
        //     int i = 0, j = arr.length-1;
        //     while(i<=j){
        //         int mid = (i+j)/2;
        //         if(arr[mid]==t) return true;
        //         else if(arr[mid]<t) i = mid+1;
        //         else j = mid-1;
        //     }
        //     return false;
        // }


        // O(log(n*m))
        public boolean searchMatrix(int[][] matrix,int target){
            int n = matrix.length, m = matrix[0].length;
            int s = 0, e = n*m-1;

            while(s<=e){
                int mid = (s+e)/2;
                int i = (mid)/m;    // row
                int j = (mid)%m;    // col
                int val = matrix[i][j];
                if(val==target) return true;
                else if(val>target) e = mid-1;
                else s = mid+1;
            }
            return false;
        }
    }
}
