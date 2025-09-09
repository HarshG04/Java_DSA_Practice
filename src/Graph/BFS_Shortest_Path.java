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
        while(!q.isEmpty()){
            // remove
            int rv = q.poll();

            // if visited
            if(visited.contains(rv)) continue;

            // add visited
            visited.add(rv);

            // self
            if(rv!=s) ans[rv] = 6;

            // add unvisited nbrs
            for(int nbr : map.get(rv)){
                if(!visited.contains(nbr)) q.add(nbr);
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
