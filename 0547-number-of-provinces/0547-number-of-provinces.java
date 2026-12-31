class Solution {
    public int findCircleNum(int[][] adj) {
        int c=0;
        int n=adj.length;
        boolean[] vis=new boolean[n];
        for(int i=0;i<n;i++){
            if(!vis[i]){
                bfs(i,adj,vis);
                c++;
            }
        }
         return c;
    }
        public static void bfs(int i, int[][]adj,boolean[]vis){
            int n=adj.length;
            vis[i]=true;
            Queue<Integer>q=new LinkedList<>();
            q.add(i);
            while(q.size()>0){
             int front=q.poll();
             for(int j=0;j<n;j++){
                if(adj[front][j]==1&&vis[j]==false){
                    q.add(j);
                    vis[j]=true;
                }
             }
            }
        }

    
}