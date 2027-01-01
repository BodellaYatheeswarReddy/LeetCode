class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<Integer> graph[]=new ArrayList[numCourses];
        for(int i=0;i<numCourses;i++){
            graph[i]=new ArrayList<>();
        }
        for(int i=0;i<prerequisites.length;i++){
            int u=prerequisites[i][1];
            int v=prerequisites[i][0];
            graph[u].add(v);
        }
        boolean vis[]=new boolean[graph.length];
        boolean stack[]=new boolean[graph.length];
        for(int i=0;i<graph.length;i++){
            if(!vis[i]){
                if(util(graph,i,vis,stack)){
                    return false;
                }
            }
        }
        return true;
    }
    public boolean util(ArrayList<Integer> graph[],int cur,boolean[] vis,boolean stack[]){
        vis[cur]=true;
        stack[cur]=true;
        for(int i=0;i<graph[cur].size();i++){
            int next=graph[cur].get(i);
            if(stack[next]) return true;
            if(!vis[next] && util(graph,next,vis,stack)) return true;
        }
        stack[cur]=false;
        return false;
    }
}