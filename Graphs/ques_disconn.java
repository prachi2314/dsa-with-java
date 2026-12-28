import java.util.*;

public class ques_disconn {
    static  class Edge{
        int src;
        int dest;
        public Edge(int s, int d){
            this.src = s;
            this.dest = d;
        }
    }
        
    public static void createGraph(ArrayList<Edge> graph[]){
        for(int i=0; i<graph.length; i++){
                graph[i] = new ArrayList<Edge>();
            }
                graph[0].add(new Edge(0, 1));
                graph[0].add(new Edge(0, 2));

                graph[1].add(new Edge(1, 0));
                graph[1].add(new Edge(1, 3));

                graph[2].add(new Edge(2, 0));
                graph[2].add(new Edge(2, 4));

                graph[3].add(new Edge(3, 1));
                graph[3].add(new Edge(3, 5));

                graph[4].add(new Edge(4, 2));
                graph[4].add(new Edge(4, 5));

                graph[5].add(new Edge(5, 3));
                graph[5].add(new Edge(5, 4));
                graph[5].add(new Edge(5, 6));

                graph[6].add(new Edge(6, 5));
    }

    public static void bfs(ArrayList<Edge> gr[], boolean vis[], int V, int start){
        Queue<Integer> hr = new LinkedList<>();

        hr.add(start);
        while (!hr.isEmpty()) {
            int curr = hr.remove();
            if (vis[curr] == false) {
                System.out.print(curr + " ");
                vis[curr] = true;
            }

            for(int i=0; i<gr[curr].size(); i++){
                Edge e = gr[curr].get(i);
                if(vis[e.dest] == false){
        
    
                hr.add(e.dest);
                }
            }
        }
    }

    public  static void dfs(ArrayList<Edge> gr[], boolean vis[], int curr){
        System.out.println(curr + " ");
        vis[curr] = true;

        for(int i=0; i<gr[curr].size(); i++){
            Edge e = gr[curr].get(i);
            if (vis[e.dest] == false) {
                dfs(gr, vis, e.dest);
            }
            
        }
    }


    public static void allPath(ArrayList<Edge> graph[], boolean vis[], String path, int tar, int curr){
        if(curr == tar){
            System.out.println(path);
            return;
        }

        for(int i= 0; i< graph[curr].size(); i++){
            Edge e = graph[curr].get(i);
            if (!vis[e.dest]) {
                vis[curr] = true;
                allPath(graph, vis, path+e.dest, tar, e.dest);
                vis[curr] = false;
            }
        }
    } 


    public static void main(String[] args) {
            /* 1---2---3
               4---5
            */
            
        int V = 7;
        int tar = 5;
        int src = 0;
        ArrayList<Edge> gr[] = new ArrayList[V];
        createGraph(gr);
        // boolean vis[] = new boolean[V];
        // for(int i=0; i<V; i++){
        //     if (vis[i] == false) {
        //         bfs(gr, vis, V, i);
        //     }                               ./
        //     System.out.println();
        // }

        allPath(gr, new boolean[V], "0", tar, src);
        
    }
    
}
