package Arrays;

public class Unique_Paths_62 {
    class Solution {
        public int uniquePaths(int m, int n) {
            return travers(m-1,n-1);
        }

        // TLE
        // public int travers(int i,int j,int m,int n){
        //     if(i==m && j==n) return 1;
        //     if(i>m || j>n) return 0;
        //     return travers(i+1,j,m,n)+travers(i,j+1,m,n);
        // }

        public int travers(int m,int n){
            return (int)fact(m+n,m);
            // System.out.println(ans);
            // return (int)ans;
        }
        public long fact(int n, int k) {
            long res = 1;

            // Use symmetry: C(n, k) == C(n, n - k)
            if (k > n - k) {
                k = n - k;
            }

            for (int i = 0; i < k; i++) {
                res *= (n - i);
                res /= (i + 1);
            }

            return res;
        }

    }
}
