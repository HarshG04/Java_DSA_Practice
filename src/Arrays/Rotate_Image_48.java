package Arrays;

public class Rotate_Image_48 {
    class Solution {
        public void rotate(int[][] matrix) {
            int n = matrix.length;
            int sr = 0, er = n-1;

            // horizonal flip
            while(sr<er){
                flip(matrix,sr,er);
                sr++;er--;
            }

            // flip row and coloumn
            for(int i=0;i<n;i++){
                for(int j=i;j<n;j++){
                    int temp = matrix[i][j];
                    matrix[i][j] = matrix[j][i];
                    matrix[j][i] = temp;
                }
            }



        }
        public void flip(int[][] arr,int r1,int r2){
            for(int i=0;i<arr.length;i++){
                int temp = arr[r1][i];
                arr[r1][i] = arr[r2][i];
                arr[r2][i] = temp;
            }
        }
    }

/*
    approach to solve
        first flip the matrix via its horizontal axis
        flip all the rows and columns

*/
}
