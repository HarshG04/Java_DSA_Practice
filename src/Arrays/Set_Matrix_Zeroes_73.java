package Arrays;

import java.util.ArrayList;
import java.util.HashMap;

public class Set_Matrix_Zeroes_73 {
    class Solution {

        // space comp = O(1)
        public void setZeroes1(int[][] matrix) {
            boolean firstRow = false, firstCol = false;
            // checking first row if having zero
            for(int i=0;i<matrix[0].length;i++){
                if(matrix[0][i]==0){
                    firstRow = true;
                    break;
                }
            }
            // checking first coloumn if having zero
            for(int i=0;i<matrix.length;i++){
                if(matrix[i][0]==0){
                    firstCol = true;
                    break;
                }
            }
            // checking from 1,1
            for(int i=1;i<matrix.length;i++){
                for(int j=1;j<matrix[0].length;j++){
                    if(matrix[i][j]==0){
                        matrix[i][0] = 0;
                        matrix[0][j] = 0;
                    }
                }
            }
            // setting rows to zero
            for(int i=1;i<matrix.length;i++){
                if(matrix[i][0]==0){
                    for(int j=1;j<matrix[0].length;j++){
                        matrix[i][j] = 0;
                    }
                }
            }

            // setting coloumn to zeros
            for(int i=1;i<matrix[0].length;i++){
                if(matrix[0][i]==0){
                    for(int j=1;j<matrix.length;j++){
                        matrix[j][i] = 0;
                    }
                }
            }

            if(firstRow){
                for(int i=0;i<matrix[0].length;i++){
                    matrix[0][i]=0;
                }
            }
            if(firstCol){
                for(int i=0;i<matrix.length;i++){
                    matrix[i][0]=0;
                }
            }

        }
        public void setZeroes(int[][] matrix) {
            HashMap<Integer,ArrayList<Integer>> map = new HashMap<>();
            for(int i=0;i<matrix.length;i++){
                for(int j=0;j<matrix[0].length;j++){
                    if(matrix[i][j]==0){
                        if(map.get(i)==null) map.put(i,new ArrayList<>());
                        map.get(i).add(j);
                    }
                }
            }

            for(int r : map.keySet()){
                for(int c : map.get(r)){
                    setZeros(matrix,r,c);
                }
            }

        }
        public void setZeros(int[][] arr,int r,int c){
            for(int i=0;i<arr[0].length;i++){
                arr[r][i] = 0;
            }
            for(int i=0;i<arr.length;i++){
                arr[i][c] = 0;
            }


        }
    }
}
