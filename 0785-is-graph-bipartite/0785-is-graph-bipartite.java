class Solution {
    public boolean isBipartite(int[][] graph) {
        int col[]=new int[graph.length];
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<graph.length;i++){
            col[i]=-1;
        }
        for(int i=0;i<graph.length;i++){
            if(col[i]==-1){
                col[i]=0;
                q.add(i);
                while(!q.isEmpty()){
                    int cur=q.remove();
                    for(int j=0;j<graph[cur].length;j++){
                        int v=graph[cur][j];
                        if(col[v]==-1){         
                            int nextcol=col[cur]==0?1:0;
                            col[v]=nextcol;
                            q.add(v);
                        }else if(col[v]==col[cur]){
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }
}