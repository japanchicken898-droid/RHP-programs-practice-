class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        boolean[] visited= new boolean[n];
        int provinces=0;
        for(int i =0;i<n;i++){
            if(!visited[i]){
                bfs(isConnected, visited, i);
                provinces++;
            }
        }
        return provinces;
    } 
    private void bfs(int[][] isConnected, boolean[] visited, int n){
        Queue<Integer> queue= new LinkedList<>();
        queue.offer(n);
        visited[n]=true;
        while(!queue.isEmpty()){
            int city=queue.poll();
            for(int i=0;i<isConnected.length;i++){
                if(isConnected[city][i]==1 && !visited[i]){
                    queue.offer(i);
                    visited[i]=true;
                }
            }
        }
    }}