package Graph;

import java.util.*;

public class BFS_Shortest_Path {
    HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();
    public BFS_Shortest_Path(int v){
        for(int i=1;i<=v;i++) map.put(i,new ArrayList<>());
    }
    public void AddEdge(int v1,int v2){
        map.get(v1).add(v2);
        map.get(v2).add(v1);
    }

    public void BFS(int s){
        Queue<Integer> q = new LinkedList<>();
        HashSet<Integer> visited = new HashSet<>();
        q.add(s);
        int[] ans = new int[map.size()+1];
        Arrays.fill(ans,-1);
        ans[s] = 0;
        while(!q.isEmpty()){
            // remove
            int rv = q.poll();

            // if visited
            if(visited.contains(rv)) continue;

            // add visited
            visited.add(rv);

            // self
//            if(rv!=s) ans[rv] = 6;

            // add unvisited nbrs
            for(int nbr : map.get(rv)){
                if(!visited.contains(nbr)){
                    if(ans[nbr]==-1)ans[nbr] = ans[rv]+6;
                    q.add(nbr);
                }
            }
        }

        for(int i=1;i< ans.length;i++){
            if(i==ans.length-1) {
                System.out.print(ans[i]);
                return;
            }
            if(i!=s) System.out.print(ans[i]+" ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int q = sc.nextInt();
        while(q-->0) {
            int v = sc.nextInt();
            BFS_Shortest_Path path = new BFS_Shortest_Path(v);
            int e = sc.nextInt();
            for (int i = 0; i < e; i++) {
                int v1 = sc.nextInt();
                int v2 = sc.nextInt();
                path.AddEdge(v1,v2);
            }
            int sv = sc.nextInt();

            path.BFS(sv);
        }
    }
}




/*
    Consider an undirected graph consisting of 'n' nodes where each node is labeled from 1 to n and the edge between any two nodes is always of length 6 . We define node 's' to be the starting position for a BFS.

    Given 'q' queries in the form of a graph and some starting node, 's' , perform each query by calculating the shortest distance from starting node 's' to all the other nodes in the graph. Then print a single line of n-1 space-separated integers listing node s's shortest distance to each of the n-1 other nodes (ordered sequentially by node number); if 's' is disconnected from a node, print -1 as the distance to that node.


    Input Format
    The first line contains an integer,q , denoting the number of queries. The subsequent lines describe each query in the following format:

    Each line contains N and M, the number of nodes and edges respectively.

    The next m lines contains u and v means that there is edge between u and v .

    The last line contains 's', the starting node.


    Constraints
    1 <= q <= 10 2 <= n <= 1000 1 <= m <= (n*(n-1))/2 1 <= u,s,v <= n


    Output Format
    You have to print n-1 integer denoting the shortest distance from s to all other nodes excluding s itself.


    Sample Input
    2
    4 2
    1 2
    1 3
    1
    3 1
    2 3
    2
    Sample Output
    6 6 -1
    -1 6
 */
