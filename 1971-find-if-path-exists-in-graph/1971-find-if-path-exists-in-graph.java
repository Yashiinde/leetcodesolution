class Solution {
    public void creategraph(ArrayList<Integer>[] graph,int[][] edges){
        for(int i=0;i<edges.length;i++){
            int m=edges[i][0];
            int n=edges[i][1];
            graph[m].add(n);
            graph[n].add(m);
        }
    }
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        if(source==destination){
            return true;
        }
        ArrayList<Integer>[] graph = new ArrayList[n];
        for (int i = 0; i < n; i++) {
             graph[i] = new ArrayList<>();
        }
        creategraph(graph,edges);
        boolean arr[]=new boolean[n];
        Queue<Integer> q1=new LinkedList<>();
        q1.add(source);
        while(!q1.isEmpty()){
            int nd=q1.poll();
            if(!arr[nd]){
                arr[nd]=true;
                for(int i=0;i<graph[nd].size();i++){
                int num=graph[nd].get(i);
                if(num==destination){
                    return true;
                }
                q1.add(num);
            }
            }
            
        }
        return false;
    }
}