import  java.util.*;

public class cycleDetect {
    static class Edge {
        int src;
        int dest;
        public  Edge(int s, int d){
            this.src = s;
            this.dest = d;
        } 
    }

    public static void createGraph(ArrayList<Edge> gr[]){
        for(int i=0; i<gr.length; i++){
            gr[i] = new ArrayList<Edge>();
        }
        gr[0].add(new Edge(0, 2));
        gr[1].add(new Edge(1, 0));
        gr[2].add(new Edge(2, 3));
        gr[3].add(new Edge(3, 0));

    }

    public static boolean isCycle(ArrayList<Edge> gr[], boolean[] vis, int curr, boolean[] rec){
        vis[curr] = true;
        rec[curr] = true;

        for(int i=0; i<gr[curr].size(); i++){
            Edge e = gr[curr].get(i);
            if(rec[e.dest]){
                return true;
            }  else if(!vis[e.dest]){
                if(isCycle(gr, vis, e.dest, rec)){
                    return true;
                }
            }
        }
        rec[curr] = false;
        return  false;
    }

    public static void main(String[] args) {

        /*  1 ---- 0 ---- 3
                    \     /
                       2 
                       */

        int V = 4;
        ArrayList<Edge> gr[] = new ArrayList[V];
        createGraph(gr);

        System.out.println(isCycle(gr, new boolean[V], 0, new boolean[V]));
    }
}
